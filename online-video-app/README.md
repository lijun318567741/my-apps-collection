# 在线视频

一款安卓在线视频 App，聚合四个公开免费视频源，全部免密钥、免登录，点开即播。

## 功能

- **首页**：10 个分类（精选电影 / 动画 / 纪录片 / 历史影像 / 经典电视 / 喜剧 / 恐怖 / 科幻 / 默片 / 开放电影），无限滚动加载
- **最新**：四个源的最新视频按发布时间倒序聚合，带相对时间和来源徽章，单源失败自动跳过
- **搜索**：同时搜索四个源，分源展示结果
- **自动更新（v1.1）**：启动自动检查 + 右上角手动检查；更新清单多源（jsDelivr 主 / GitHub raw / gh-proxy 备），APK 多源下载（Gitee Release 主 / GitHub / gh-proxy），下载后 SHA-256 与签名证书指纹双校验再安装；清单见仓库内 `update.json`
- **播放器**：mp4 / webm 直播；PeerTube 的 HLS 流用开源 [hls.js](https://github.com/video-dev/hls.js)（Apache-2.0）播放，本地打包不依赖 CDN；支持倍速（0.5–2x）、全屏横屏、收藏、观看历史

## 视频源

| 来源 | 说明 |
| --- | --- |
| [Internet Archive](https://archive.org) | 数百万部公版 / CC 影片，分类与最新均来自其免密钥接口 |
| [PeerTube](https://joinpeertube.org) | 联邦式开源视频平台，经 SepiaSearch 全网索引搜索 |
| [Wikimedia Commons](https://commons.wikimedia.org) | CC 授权免费媒体库 |
| [NASA Image and Video Library](https://images.nasa.gov) | NASA 航天影像，免密钥接口 |

内容均为公开免费 / 公版 / CC 授权，不含院线版权内容。个别条目可能无可播放文件或加载较慢，换一部即可。

## 构建

需要 JDK 17 和 Android SDK（platform-tools、build-tools、android-34 平台）。`build.sh` 会自动探测 `~/workspace/tools/` 下的工具链，也可通过环境变量 `JAVA_HOME` / `ANDROID_HOME` 指定。

```bash
bash build.sh
# 产物：out/online-video.apk（debug 自签名）
```

注意：签名用的 `debug.keystore` 不在仓库中，首次构建前请自行生成：

```bash
keytool -genkeypair -keystore debug.keystore -alias androiddebugkey \
  -keyalg RSA -keysize 2048 -validity 10000 \
  -storepass android -keypass android -dname "CN=Android Debug,O=Android,C=US"
```

图标（`app/src/main/res/mipmap-*/ic_launcher.png`）为二进制文件，未随源码同步，构建前请自行放入任意 PNG 图标。

## 安装

下载 APK 后点开安装，系统提示时允许「安装未知应用」即可。需要安卓 7.0（API 24）以上，全程在线播放，需要网络。

## 技术说明

原生 WebView 壳（`MainActivity.java`）+ 单页 Web App（`app/src/main/assets/www/index.html`），包名 `com.muse.onlinevideo`，minSdk 24 / targetSdk 34。
