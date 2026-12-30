# 安卓 App 自动更新国内直连镜像方案 v1

> 议事厅三步走·听话度实测 | 老五 | 2026-12-31
> 适用：nasdaq-etf-app、qr-assistant-app、file-manager-app 等个人工具（GitHub Release 更新源，国内直连不稳定）

## 结论先行

**推荐组合：更新清单多源 + APK 三源竞速 + 双校验。**

| 角色 | 方案 | 理由 |
|---|---|---|
| 更新清单（update.json）主源 | jsDelivr CDN（仓库内文件） | 正规 CDN、国内有节点、免费免注册；清单文件远小于 20MB 上限 |
| 更新清单备源 | Gitee 仓库 raw + GitHub raw | 任一可达即可查到新版 |
| APK 主源（国内） | Gitee Release 附件 | 国内服务器直连，免费版附件单文件上限 100MB、单仓库附件总容量 1GB，个人工具够用 |
| APK 备源 1 | GitHub Release 直连 | 官方源，时好时坏 |
| APK 备源 2 | 公共 gh-proxy 前缀镜像（如 gh-proxy.com） | 零配置拼接原链接；可用性会变，只能当备源 |
| 长期主源（可选升级） | 自建 Cloudflare Worker 版 gh-proxy（hunshcn/gh-proxy，MIT），白名单只放自己的仓库 | 免费额度每天 10 万请求，个人更新量绰绰有余；域名自己掌控，不怕公共镜像跑路 |
| 校验（必备） | update.json 内置 APK 的 SHA-256 + 应用内固定签名证书指纹 | 镜像是中间人，篡改靠这两道拦；Android 本身也强制更新包与已装包同签名 |

一句话：**清单走 jsDelivr，APK 国内走 Gitee、海外走 GitHub、公共镜像兜底，下载完先验哈希和签名再弹安装。** 自建 Worker 是第二阶段升级，不阻塞第一阶段上线。

## 各方案核实结果

### 1. GitHub Release 直连（现状）
- 优点：官方、零维护、单附件上限 2GiB。
- 缺点：国内 raw 和 Release 下载经常超时（2026-12-12 国内实测博客结论，见来源）。
- 定位：保留为备源，不再当唯一源。

### 2. 公共 gh-proxy 类前缀镜像
- 用法：原 GitHub 链接前拼镜像前缀，如 `https://gh-proxy.com/https://github.com/用户/仓库/releases/download/v1.0/app.apk`。
- 2026-12-12 国内实测可用：gh-proxy.com（首选）、tvv.tw、ghproxy.imciel.com、fastgit.cc 等；ghproxy.net 当次复测源码包 500、clone 超时；ghfast.top、ghproxy.com（旧）已失效。说明这类站**换代很快**，写死一个必死，必须做多源 + 清单可远程更新镜像列表。
- 风险：①中间人可篡改/替换文件 → 靠 SHA-256 + 签名指纹拦截；②记录访问 IP 与下载内容；③随时关停或被墙；④条款不明，个人自用低风险，不建议把带 Token 的私有仓库链接喂给公共镜像（Token 会落到镜像运营者手里）。
- 成本：免费免注册。
- 定位：备源兜底，绝不作唯一源。

### 3. Gitee 同步仓库 + Release
- 免费版配额（Gitee 帮助中心）：1000 个仓库、总容量 5GB、单仓库 500MB、单文件 50MB；附件单文件 100MB、单仓库附件总容量 1GB。个人工具 APK 一般几 MB 到几十 MB，够用；注意只保留最近几个版本附件，避免 1GB 附件额度顶满。
- 同步方式：①Gitee「导入已有仓库」只同步源码，Release 附件不保证联动、更新需手动刷新；②用开源工具 release2gitee（Rust，同步 GitHub Release 到 Gitee Release，支持把 latest.json 里的 GitHub 地址替换为 Gitee 地址）或 GitHub Actions 在发版时双发。推荐发版流程双发，不靠事后同步。
- 风险：国内平台内容审核（公开仓库需合规）；账号需本人注册维护；附件额度有限。
- 成本：免费。需要李俊本人注册/登录 Gitee（账号类事项本人操作）。
- 定位：**国内 APK 主源**。

### 4. jsDelivr CDN
- 只能加速仓库内文件，**不能下载 Release 附件**；单文件上限 20MB，仓库须公开；分支文件有约 12 小时 CDN 缓存，tag/提交号文件长期缓存。
- 定位：**update.json 清单主源**（清单放仓库根目录，用 tag 或分支路径）；APK 若小于 20MB 且直接提交进仓库也能走它，但会撑大仓库历史，不推荐。

### 5. 自建 Cloudflare Worker gh-proxy
- 开源项目 hunshcn/gh-proxy（MIT，约 9 千星）：单个 index.js 粘贴到 Cloudflare Worker 即可部署，支持 Release/archive/raw/clone；可设 whiteList 只允许自己的仓库，防止被别人白嫖流量。
- 成本：Workers 免费版每天 10 万请求、每分钟 1000 次上限；按请求数计费不按流量，APK 下载一次算一次请求，个人量级免费。需本人注册 Cloudflare（免费计划，不绑卡）。
- 风险：workers.dev 子域名国内可达性一般，绑自有域名更稳（域名需购买，与「只免费」冲突时可先用子域名实测）；Worker 本质仍是转发，校验照样必备。
- 定位：第二阶段长期主源候选，先实测子域名在国内的速度再定。

### 6. 自建更新服务器（Oracle 服务器 + HTTPS）
- 已有 Oracle 服务器可放静态文件 + Nginx/Caddy 自动 HTTPS；带宽和线路质量取决于机房位置，国内直连海外机房未必比 Gitee 快。
- 成本：服务器已有则零新增；域名/证书可用免费子域名 + Let's Encrypt。
- 风险：自己运维、被扫、流量费（免费额度内注意监控）。
- 定位：备选，不优先于 Gitee + Worker。

### 7. 清华 TUNA 等高校镜像
- mirrors.tuna.tsinghua.edu.cn/github-release 只收录知名项目，**不会收录个人仓库**，对自研 App 无用。排除。

### 8. Obtainium 类更新管理器（旁路方案）
- 开源 Obtainium 可统一管理 GitHub/GitLab/F-Droid 等来源的 App 更新，支持直接 APK 链接与 HTML 页抓取。但它本身也要解决 GitHub 直连问题，且多装一个管理器不符合「App 内自动更新」的既有体验。定位：了解即可，不采用。

## 对比表

| 方案 | 国内直连 | 免费不绑卡 | 稳定性 | 维护成本 | 主要风险 | 定位 |
|---|---|---|---|---|---|---|
| GitHub Release 直连 | 差 | 是 | 官方但链路差 | 零 | 超时失败 | 备源 |
| 公共 gh-proxy 镜像 | 较好（时变） | 是 | 差，换代快 | 零 | 中间人篡改、关停 | 兜底备源 |
| Gitee Release | 好 | 是 | 好 | 发版双发 | 附件额度、审核 | **APK 主源** |
| jsDelivr | 好 | 是 | 好 | 零 | 不支持 Release、20MB 上限、缓存延迟 | **清单主源** |
| 自建 CF Worker | 待实测 | 是 | 好 | 一次部署 | 子域名可达性 | 长期升级 |
| Oracle 自建服务器 | 看机房 | 已有服务器则零新增 | 中 | 运维 | 带宽/被扫 | 备选 |
| TUNA 高校镜像 | 好 | 是 | 好 | 零 | 不收个人仓库 | 排除 |

## 接入设计

### update.json 格式（放仓库根目录，各 App 一份）

```json
{
  "app": "nasdaq-etf-app",
  "versionCode": 590,
  "versionName": "5.9.0",
  "changelog": "修复盘前分时图连续性",
  "apkSize": 12345678,
  "sha256": "APK 文件的 SHA-256（64 位十六进制）",
  "certSha256": "签名证书 SHA-256 指纹（应用内同时硬编码一份，清单里的仅作对照）",
  "mirrors": [
    "https://gitee.com/用户/nasdaq-etf-app/releases/download/v5.9.0/app.apk",
    "https://github.com/lijun318567741/nasdaq-etf-app/releases/download/v5.9.0/app.apk",
    "https://gh-proxy.com/https://github.com/lijun318567741/nasdaq-etf-app/releases/download/v5.9.0/app.apk"
  ],
  "minSupportedVersionCode": 500
}
```

要点：镜像列表放在清单里，公共镜像失效时只改清单、不用发新版 App；清单本身从 jsDelivr / Gitee raw / GitHub raw 三处竞速获取。

### 多源竞速逻辑（伪代码）

```
清单源 = [jsDelivr清单URL, GiteeRaw清单URL, GitHubRaw清单URL]
update = 竞速获取(清单源, 超时5秒, 取第一个成功且JSON合法的)
if update.versionCode <= 本机versionCode: 结束（已是最新）

for 源 in update.mirrors（按顺序，失败自动切下一个）:
    下载 APK（支持 Range 断点续传，单源超时30秒无数据则切换）
    if 下载完成: break
if 全部失败: 提示用户稍后重试，记录中文错误日志（不弹错误横幅，沿用既有规矩）

校验1: SHA-256(下载文件) == update.sha256，否则删文件、换源重下
校验2: 解析 APK 签名证书指纹 == 应用内硬编码指纹，否则拒绝安装并告警
两道都过 → 调起系统安装器
```

说明：Android 系统本身强制更新包与已装应用同签名，中间人换包会被系统拒绝；但首次安装无此保护，且同签名校验防不住「清单和 APK 被一起换成旧版本回滚」，所以哈希 + 版本号只升不降两道都要。签名私钥务必离线备份，丢了就再也发不了能覆盖安装的更新。

### 发版流程（每版固定动作）

1. 打包签名 APK，算 SHA-256 与文件大小。
2. GitHub Release 与 Gitee Release 双发同一 APK。
3. 更新仓库内 update.json（版本号、哈希、镜像列表），提交。
4. 手机端打开 App 自动查清单 → 竞速下载 → 校验 → 弹安装。全程用户只点一次安装确认。

## 自测结论（2026-12-31）

测试环境说明：以下连通性测试在本机（海外网络）执行，只能证明各端点当前存活与协议可用，**不能代表国内速度**；国内可用性引用 2026-12-12 国内实测博客数据。国内真机速度需李俊手机上实测，这一步我替代不了。

| 端点 | 结果 | 耗时 |
|---|---|---|
| GitHub raw 直连 | 200 | 0.53s |
| jsDelivr 清单类文件 | 200 | 0.51s |
| gh-proxy.com 前缀 raw | 200 | 0.67s |
| ghproxy.net 前缀 raw | 200 | 10.79s（明显慢，与国内复测不稳定互相印证） |
| github.akams.cn 前缀 raw | 404 | 1.31s（该路径格式不通，不推荐） |
| Gitee 首页 | 200 | 7.98s（海外访问国内站慢属正常，不代表国内速度） |
| TUNA github-release | 200 | 2.16s（存活但不收个人仓库） |
| Release 附件直连（Range 64KB） | 206 | 1.08s |
| Release 附件经 gh-proxy.com（Range 64KB） | 206 | 0.86s，支持断点续传 |
| Release 附件经 ghproxy.net（Range 64KB） | 206 | 11.42s |

结论：推荐组合的每个端点当前都存活可用；ghproxy.net 慢且不稳定，降为不用；github.akams.cn 该格式 404，排除。

## 卡点与待裁决

1. **Gitee 账号**：需李俊本人注册/登录并建同步仓库（账号事项本人操作），这是国内主源落地的前置条件。
2. **国内真机测速**：Gitee Release、gh-proxy.com、jsDelivr 在李俊手机网络下的真实速度，需真机验证后定最终源顺序。
3. **自建 Worker**：是否注册 Cloudflare 免费计划部署自有镜像（第二阶段），以及 workers.dev 子域名国内可达性实测。
4. **存量 App 改造**：现有 App 更新逻辑需按本方案改一版（清单竞速 + 三源下载 + 双校验），改造后用户需手动装一次，之后自动更新才走新通道——与扫码助手待确认的「手动装一次」可合并进行。

## 来源

- GitHub 加速镜像 2026-12-12 国内实测：https://zachthinking.github.io/posts/github-proxy-mirror/
- jsDelivr 限制（20MB、不支持 Release 附件）：https://blog.blazingcdn.com/en-us/boost-repo-speeds-github-cdn-tips-faster-delivery ；https://freetier.wiki/services/jsdelivr/
- Gitee 免费版配额：https://help.gitee.com/questions/Gitee%E4%BA%A7%E5%93%81%E9%85%8D%E9%A2%9D%E8%AF%B4%E6%98%8E
- release2gitee 同步工具：https://crates.io/crates/release2gitee/0.9.8
- hunshcn/gh-proxy（MIT，Workers 免费额度）：https://github.com/hunshcn/gh-proxy
- APK 签名与 SHA-256 校验：https://ghostbee.io/guide/verify-an-apk
- Obtainium 来源支持：https://www.androidauthority.com/obtainium-how-to-add-update-android-apps-3677522/
