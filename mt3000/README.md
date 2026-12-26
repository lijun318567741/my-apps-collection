# MT3000（GL.iNet Beryl AX）固件收藏

GL-MT3000 固件分析、刷机要点与相关链接。**本文件夹只放文档和链接，不放固件镜像、不含任何节点配置与密码。**

## 结论摘要

- **需求是「小猫咪节点开机可用 + 远程控制」→ 用官方 OpenWrt 定制固件**（24.10.8 + mihomo 预装 + Tailscale 预装），节点自行填入。
- **FanchmWrt（博主 TT/destan19）**：强项是上网行为管理/OAF/OPAssistant 适配，但官网无 MT3000 预编译包（需自编译），且不预装代理插件。想做家庭/门店上网管控再考虑。
- **原厂固件**：无线与旅行功能最好；务必升到 4.11.4 以上（2026-11 GoodCloud 安全事件），远程管理用 Tailscale、慎开 GoodCloud。
- **ImmortalWrt / iStoreOS**：均支持 MT3000，插件生态/应用商店省事；iStoreOS 首次需 U-Boot 刷 factory 包。

详细逐项对比见 [MT3000固件分析.md](MT3000固件分析.md)，刷机步骤见 [刷机说明.md](刷机说明.md)。

## OPAssistant（手机管理 OpenWrt）

- 官网：https://www.openappfilter.com/en/app.html
- 安卓版 APK（官网直链，开源 1.1.0）：https://www.openappfilter.com/assets/app/OPAssistant1.1.0.apk
  - 包名 `com.openappfilter.opassistant`，versionName 1.1.0
  - SHA256：`08d8b70698870ccd6bedae0054c38db69bf69da492aae57739fc8dd277faa2d0`
  - 说明：2.x 版目前只有 iOS 上架（2.0.7），安卓官网仍为 1.1.0 开源版；2.x 暂时闭源。APK 只放链接不入库（体积与版权原因，且官网更新后链接即最新）。
- iOS：App Store 搜索 OPAssistant
- 开源仓库：https://github.com/destan19/OPAssistant

## 相关链接

- OpenWrt 官方：https://openwrt.org/toh/gl.inet/gl_mt3000
- GL.iNet 固件下载：https://dl.gl-inet.com/router/mt3000/
- ImmortalWrt：https://immortalwrt.org/
- iStoreOS：https://site.istoreos.com/en/device/
- FanchmWrt：https://www.fanchmwrt.com/ ｜ 文档 http://doc.openappfilter.com/fanchmwrt
- mihomo：https://github.com/MetaCubeX/mihomo
- Tailscale：https://tailscale.com/
