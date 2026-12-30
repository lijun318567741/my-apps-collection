package com.muse.onlinevideo;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.widget.ProgressBar;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/**
 * 自动更新：清单多源（jsDelivr 主 / GitHub raw / gh-proxy 备），
 * APK 多源顺序 fallback（Gitee 主 / GitHub / gh-proxy），
 * 下载后 SHA-256 + 签名证书指纹双校验再调起安装。
 * 方案见《安卓App自动更新国内直连镜像方案-v1》。
 */
public class UpdateManager {
    private static final String[] MANIFEST_URLS = {
            "https://cdn.jsdelivr.net/gh/lijun318567741/my-apps-collection@main/online-video-app/update.json",
            "https://raw.githubusercontent.com/lijun318567741/my-apps-collection/main/online-video-app/update.json",
            "https://gh-proxy.com/https://raw.githubusercontent.com/lijun318567741/my-apps-collection/main/online-video-app/update.json"
    };
    // 应用内硬编码签名证书 SHA-256 指纹（与 v1.0 同一 debug.keystore）
    private static final String CERT_SHA256 =
            "46480336dab8131912c94ab82e333393d2ad4d86a93e44023225e8ea0c2ef060";

    private final Activity activity;
    private volatile boolean busy = false;

    public UpdateManager(Activity activity) {
        this.activity = activity;
    }

    public int currentVersionCode() {
        try {
            PackageInfo pi = activity.getPackageManager()
                    .getPackageInfo(activity.getPackageName(), 0);
            return Build.VERSION.SDK_INT >= 28 ? (int) pi.getLongVersionCode() : pi.versionCode;
        } catch (Exception e) {
            return 0;
        }
    }

    public String currentVersionName() {
        try {
            return activity.getPackageManager()
                    .getPackageInfo(activity.getPackageName(), 0).versionName;
        } catch (Exception e) {
            return "";
        }
    }

    /** manual=true 为用户手动检查（有结果提示）；false 为启动自动检查（静默失败）。 */
    public void checkUpdate(final boolean manual) {
        if (busy) return;
        busy = true;
        if (manual) toast("正在检查更新…");
        new Thread(() -> {
            JSONObject manifest = null;
            String lastError = "";
            for (String url : MANIFEST_URLS) {
                try {
                    manifest = fetchManifest(url);
                    if (manifest != null) break;
                } catch (Exception e) {
                    lastError = String.valueOf(e.getMessage());
                }
            }
            final JSONObject m = manifest;
            final String err = lastError;
            activity.runOnUiThread(() -> {
                busy = false;
                if (m == null) {
                    if (manual) toast("检查更新失败：网络不通，请稍后再试");
                    return;
                }
                int remoteCode = m.optInt("versionCode", 0);
                if (remoteCode <= currentVersionCode()) {
                    if (manual) toast("已是最新版本 v" + currentVersionName());
                    return;
                }
                String versionName = m.optString("versionName", "");
                String changelog = m.optString("changelog", "");
                new AlertDialog.Builder(activity)
                        .setTitle("发现新版本 v" + versionName)
                        .setMessage(changelog.isEmpty() ? "有新版本可用，是否立即更新？" : changelog)
                        .setPositiveButton("立即更新", (d, w) -> downloadAndInstall(m))
                        .setNegativeButton("稍后", null)
                        .show();
            });
        }).start();
    }

    private JSONObject fetchManifest(String url) throws Exception {
        HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
        conn.setConnectTimeout(5000);
        conn.setReadTimeout(5000);
        conn.setInstanceFollowRedirects(true);
        conn.setRequestProperty("User-Agent", "MuseOnlineVideo/" + currentVersionName());
        int code = conn.getResponseCode();
        if (code != 200) throw new Exception("HTTP " + code);
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) sb.append(line);
        }
        JSONObject json = new JSONObject(sb.toString());
        if (!json.has("versionCode") || !json.has("mirrors")) throw new Exception("清单格式不对");
        return json;
    }

    private void downloadAndInstall(final JSONObject manifest) {
        if (busy) return;
        busy = true;
        final ProgressBar bar = new ProgressBar(activity, null,
                android.R.attr.progressBarStyleHorizontal);
        bar.setMax(100);
        final AlertDialog dialog = new AlertDialog.Builder(activity)
                .setTitle("正在下载更新…")
                .setView(bar)
                .setCancelable(false)
                .create();
        dialog.show();

        new Thread(() -> {
            JSONArray mirrors = manifest.optJSONArray("mirrors");
            String expectedSha = manifest.optString("sha256", "").toLowerCase();
            File apk = new File(activity.getCacheDir(), "update.apk");
            boolean ok = false;
            String failReason = "所有下载源都失败";
            if (mirrors != null) {
                for (int i = 0; i < mirrors.length() && !ok; i++) {
                    String url = mirrors.optString(i, "");
                    if (url.isEmpty()) continue;
                    try {
                        download(url, apk, bar);
                        String actualSha = sha256Of(apk);
                        if (!expectedSha.isEmpty() && !expectedSha.equals(actualSha)) {
                            failReason = "下载文件校验不通过，已丢弃";
                            apk.delete();
                            continue;
                        }
                        if (!verifyCert(apk)) {
                            failReason = "安装包签名校验不通过，已拒绝";
                            apk.delete();
                            continue;
                        }
                        ok = true;
                    } catch (Exception e) {
                        failReason = "下载失败：" + e.getMessage();
                    }
                }
            }
            final boolean success = ok;
            final String reason = failReason;
            activity.runOnUiThread(() -> {
                busy = false;
                dialog.dismiss();
                if (success) {
                    installApk(apk);
                } else {
                    toast(reason + "，请稍后再试");
                }
            });
        }).start();
    }

    private void download(String url, File dest, ProgressBar bar) throws Exception {
        HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
        conn.setConnectTimeout(10000);
        conn.setReadTimeout(30000);
        conn.setInstanceFollowRedirects(true);
        conn.setRequestProperty("User-Agent", "MuseOnlineVideo/" + currentVersionName());
        int code = conn.getResponseCode();
        if (code != 200 && code != 206) throw new Exception("HTTP " + code);
        long total = conn.getContentLengthLong();
        try (InputStream in = conn.getInputStream();
             FileOutputStream out = new FileOutputStream(dest)) {
            byte[] buf = new byte[65536];
            long done = 0;
            int n;
            while ((n = in.read(buf)) > 0) {
                out.write(buf, 0, n);
                done += n;
                if (total > 0) {
                    final int pct = (int) (done * 100 / total);
                    activity.runOnUiThread(() -> bar.setProgress(pct));
                }
            }
        }
        if (dest.length() == 0) throw new Exception("下载文件为空");
    }

    private String sha256Of(File file) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        try (InputStream in = new FileInputStream(file)) {
            byte[] buf = new byte[65536];
            int n;
            while ((n = in.read(buf)) > 0) md.update(buf, 0, n);
        }
        return toHex(md.digest());
    }

    private boolean verifyCert(File apk) {
        try {
            PackageManager pm = activity.getPackageManager();
            Signature[] sigs;
            if (Build.VERSION.SDK_INT >= 28) {
                PackageInfo pi = pm.getPackageArchiveInfo(apk.getAbsolutePath(),
                        PackageManager.GET_SIGNING_CERTIFICATES);
                if (pi == null || pi.signingInfo == null) return false;
                sigs = pi.signingInfo.getApkContentsSigners();
            } else {
                @SuppressWarnings("deprecation")
                PackageInfo pi = pm.getPackageArchiveInfo(apk.getAbsolutePath(),
                        PackageManager.GET_SIGNATURES);
                if (pi == null) return false;
                @SuppressWarnings("deprecation")
                Signature[] s = pi.signatures;
                sigs = s;
            }
            if (sigs == null || sigs.length == 0) return false;
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            String digest = toHex(md.digest(sigs[0].toByteArray()));
            return CERT_SHA256.equalsIgnoreCase(digest);
        } catch (Exception e) {
            return false;
        }
    }

    private void installApk(File apk) {
        if (Build.VERSION.SDK_INT >= 26
                && !activity.getPackageManager().canRequestPackageInstalls()) {
            new AlertDialog.Builder(activity)
                    .setTitle("需要允许安装")
                    .setMessage("请在系统设置里允许「在线视频」安装应用，回来再点检查更新。")
                    .setPositiveButton("去设置", (d, w) -> {
                        Intent intent = new Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                                Uri.parse("package:" + activity.getPackageName()));
                        activity.startActivity(intent);
                    })
                    .setNegativeButton("取消", null)
                    .show();
            return;
        }
        Uri uri = Uri.parse("content://com.muse.onlinevideo.apkprovider/update.apk");
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setDataAndType(uri, "application/vnd.android.package-archive");
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION
                | Intent.FLAG_ACTIVITY_NEW_TASK);
        activity.startActivity(intent);
    }

    private static String toHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) sb.append(String.format("%02x", b));
        return sb.toString();
    }

    private void toast(String msg) {
        Toast.makeText(activity, msg, Toast.LENGTH_LONG).show();
    }
}
