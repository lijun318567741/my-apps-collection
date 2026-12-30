# 老五练手·第1件：GitHub 开源学习沉淀清单 v1

> 查询日期：2026-12-31。数据来源：GitHub 连接器 `search_repositories`（按星数排序，限定 2025-01-01 后有推送），星数/fork/许可证/最近推送均为查询当日工具返回的真实值，会随时间变化。已剔除与主题无关的刷量/垃圾仓库；星数高不等于质量高，许可证为 `NOASSERTION` 表示 GitHub 未识别出标准许可证，商用/分发前必须看仓库 LICENSE 原文。

**结论先行**：8 个方向共筛出 39 个活跃仓库。最值得先学的不是星数最高的，而是能直接补李俊现有项目短板的五件：安卓自动更新、网格回测验证、财经视频流水线、免费 LLM API 清单、Muse 技能沉淀方法（见文末 Top5）。

## 1. 安卓个人工具开发

| 仓库 | ★/fork | 许可证 | 最近推送 | 学什么 | 怎么用到李俊项目 |
|---|---|---|---|---|---|
| [android/nowinandroid](https://github.com/android/nowinandroid) | 22255/4762 | Apache-2.0 | 2026-12-26 | 官方 Compose 完整 App 架构、模块化、离线优先 | 纳指看盘/文件管家的架构模板，紧凑表格 UI 的 Compose 写法 |
| [ImranR98/Obtainium](https://github.com/ImranR98/Obtainium) | 23298/802 | GPL-3.0 | 2026-12-23 | 从 GitHub Release 直取 APK 更新的完整机制 | 解决「一次装好、以后自动更新」：自研 App 可借鉴其 Release 检测与签名校验思路（GPL，只学思路不抄码） |
| [azhon/AppUpdate](https://github.com/azhon/AppUpdate) | 2468/355 | Apache-2.0 | 2026-05-09 | 轻量可定制的 App 内版本更新库 | 直接评估接入扫码助手/文件管家，替代手写更新检查 |
| [zhanghai/MaterialFiles](https://github.com/zhanghai/MaterialFiles) | 9928/848 | GPL-3.0 | 2026-10-15 | 文件管理、真实类型识别、SAF 权限处理 | 文件管家 v2.3 的对照样本：垃圾分级、批量操作交互 |
| [jenly1314/ZXingLite](https://github.com/jenly1314/ZXingLite) | 3376/511 | Apache-2.0 | 2026-06-16 | 精简极速扫码、微信/支付宝样式扫描框 | 扫码助手扫码速度与扫描框样式优化；同作者 MLKit 库可补离线 OCR |

## 2. Muse 技能 / Agent Skills

| 仓库 | ★/fork | 许可证 | 最近推送 | 学什么 | 怎么用到李俊项目 |
|---|---|---|---|---|---|
| [aicodedecode/awesome-muse-skills](https://github.com/aicodedecode/awesome-muse-skills) | 1173/219 | MIT | 2026-12-30 | 3485 个 SKILL.md 技能的分类与安全审查方法 | 议事厅能力库的分类法与技能入库前审查清单 |
| [microsoft/SkillOpt](https://github.com/microsoft/SkillOpt) | 20405/1938 | MIT | 2026-12-30 | 用轨迹反馈+验证门迭代优化自然语言技能 | 把「学完要沉淀可复用技能」做成可验证流程：技能改版先过验证再入库 |
| [punkpeye/awesome-mcp-servers](https://github.com/punkpeye/awesome-mcp-servers) | 99756/24417 | MIT | 2026-12-29 | MCP 服务器大全（数据源/工具接入） | 给议事厅找现成连接器：行情、比价、文件等先查这里再自建 |
| [nextlevelbuilder/ui-ux-pro-max-skill](https://github.com/nextlevelbuilder/ui-ux-pro-max-skill) | 176488/18232 | MIT | 2026-12-29 | 把 UI/UX 设计知识打包成 Agent 技能 | 参考其结构做「照截图做紧凑表格 UI」的自有技能；星数异常高，只学结构不盲信 |

## 3. 纳指 ETF 与网格回测

| 仓库 | ★/fork | 许可证 | 最近推送 | 学什么 | 怎么用到李俊项目 |
|---|---|---|---|---|---|
| [kernc/backtesting.py](https://github.com/kernc/backtesting.py) | 9580/1643 | AGPL-3.0 | 2026-08-05 | 轻量回测框架、参数优化、结果可视化 | 验证「纳指大表哥」网格说法：同一数据跑网格参数扫描，产出可复核结论 |
| [Drakkar-Software/OctoBot](https://github.com/Drakkar-Software/OctoBot) | 7092/1351 | GPL-3.0 | 2026-12-29 | Grid/DCA 策略的完整实现与界面 | 拆其网格下单/仓位管理逻辑，移植思路到纳指 ETF 模拟盘（不接真实交易） |
| [myhhub/stock](https://github.com/myhhub/stock) | 15781/3193 | Apache-2.0 | 2026-04-02 | A股数据获取、指标、形态识别、策略回测 | 借鉴数据层与指标计算，补纳指 App 的成分股指标口径 |
| [JerBouma/FinanceDatabase](https://github.com/JerBouma/FinanceDatabase) | 9794/1025 | MIT | 2026-12-29 | 30 万+ 股票/ETF/指数符号数据库 | 纳指 ETF 与成分股清单的数据源候选，先核对覆盖与更新频率 |
| [HKUDS/Vibe-Trading](https://github.com/HKUDS/Vibe-Trading) | 44967/7003 | MIT | 2026-12-30 | 个人交易 Agent 的研究/回测工作流 | 参考其「研究→回测→报告」流水线，做议事厅财经研究技能骨架 |

## 4. 财经短视频

| 仓库 | ★/fork | 许可证 | 最近推送 | 学什么 | 怎么用到李俊项目 |
|---|---|---|---|---|---|
| [remotion-dev/remotion](https://github.com/remotion-dev/remotion) | 82540/7375 | NOASSERTION（自定义许可，商用需核对） | 2026-12-30 | 用 React 代码生成视频、数据驱动动画 | 纳指数据短视频主引擎：真实曲线平滑动画、黄白双行字幕可代码化批量产 |
| [ManimCommunity/manim](https://github.com/ManimCommunity/manim) | 45223/3789 | MIT | 2026-12-30 | 数学/数据动画引擎 | 溢价率、网格收益等概念讲解镜头，与 Remotion 二选一或混剪 |
| [rany2/edge-tts](https://github.com/rany2/edge-tts) | 13029/1302 | NOASSERTION | 2026-12-29 | 免费神经语音 TTS + SRT 字幕生成，无需 API key | 财经视频配音与字幕时间轴自动化；语调起伏靠 SSML 参数调 |
| [Anil-matcha/AI-Youtube-Shorts-Generator](https://github.com/Anil-matcha/AI-Youtube-Shorts-Generator) | 6911/1295 | MIT | 2026-12-18 | 长视频切 9:16 短视频、Whisper 字幕、亮点检测 | 把长版纳指解读自动切短视频的流水线参考 |
| [JuneYaooo/rea-video](https://github.com/JuneYaooo/rea-video) | 23048/3188 | Apache-2.0 | 2026-12-30 | 逐镜头逆向拆解参考视频并复刻 | 拆「纳指大表哥」版式节奏，沉淀成可复用模板（只学版式不抄内容） |

## 5. 免费 AI 资源

| 仓库 | ★/fork | 许可证 | 最近推送 | 学什么 | 怎么用到李俊项目 |
|---|---|---|---|---|---|
| [mnfst/awesome-free-llm-apis](https://github.com/mnfst/awesome-free-llm-apis) | 16081/2071 | CC0-1.0 | 2026-12-30 | 永久免费 LLM API 清单 | 免费额度组合的主清单；逐个核对「不绑卡」再开通 |
| [open-free-llm-api/awesome-freellm-apis](https://github.com/open-free-llm-api/awesome-freellm-apis) | 7142/1139 | MIT | 2026-12-30 | 250+ 免费 LLM API、每日同步、标注绑卡状态与限速 | 与上表交叉验证，优先挑标注不绑卡、限速够用的 |
| [zebbern/no-cost-ai](https://github.com/zebbern/no-cost-ai) | 2521/332 | MIT | 2026-09-21 | 80+ 免费 AI 服务（聊天/图片/视频/语音/API） | 财经视频配音、封面图等免费工具候选池 |
| [public-api-lists/public-api-lists](https://github.com/public-api-lists/public-api-lists) | 16708/2285 | MIT | 2026-09-14 | 免费公开 API 大全（可搜索） | 行情、汇率、天气等 App 数据源先查这里 |
| [LibreChat-AI/LibreChat](https://github.com/LibreChat-AI/LibreChat) | 48769/10055 | MIT | 2026-12-30 | 自托管多模型聚合平台（Agent/MCP/Skills） | 把多个免费 API 聚合成一个自用入口的参考架构 |

## 6. 路由器与网络工具

| 仓库 | ★/fork | 许可证 | 最近推送 | 学什么 | 怎么用到李俊项目 |
|---|---|---|---|---|---|
| [immortalwrt/immortalwrt](https://github.com/immortalwrt/immortalwrt) | 12228/4241 | NOASSERTION | 2026-12-30 | 面向国内用户的 OpenWrt 变体 | MT3000 固件的对照上游：包管理、中文生态、驱动适配 |
| [XIU2/CloudflareSpeedTest](https://github.com/XIU2/CloudflareSpeedTest) | 30809/5636 | GPL-3.0 | 2026-09-15 | Cloudflare 优选 IP 延迟/下载测速 | CF优选扫描 App 的算法对照：并发测速、结果排序口径 |
| [smartdns/smartdns](https://github.com/smartdns/smartdns) | 11585/1259 | GPL-3.0 | 2026-12-30 | 本地 DNS 选最快 IP，支持 DoT/DoH/DoQ | 路由器 DNS 优化与境外测速 App 的解析层思路 |
| [vernesong/OpenClash](https://github.com/vernesong/OpenClash) | 28713/4110 | MIT | 2026-12-29 | OpenWrt 上的 Clash 客户端与规则管理 | 学其分流规则组织方式，服务 MT3000 日常维护 |
| [SagerNet/sing-box](https://github.com/SagerNet/sing-box) | 41471/5159 | NOASSERTION | 2026-12-28 | 通用代理平台核心（多协议、路由规则） | 理解现代代理核心的路由/入站出站模型，辅助网络工具选型 |

## 7. 全网比价

| 仓库 | ★/fork | 许可证 | 最近推送 | 学什么 | 怎么用到李俊项目 |
|---|---|---|---|---|---|
| [dgtlmoon/changedetection.io](https://github.com/dgtlmoon/changedetection.io) | 36769/2386 | Apache-2.0 | 2026-12-28 | 网页变更/降价/补货监控与告警 | 比价 App 的降价提醒引擎参考：监控频率、告警去重 |
| [jez500/pricebuddy](https://github.com/jez500/pricebuddy) | 1874/152 | GPL-3.0 | 2026-12-21 | 自托管价格追踪与通知 | 价格历史曲线与「到价通知」的产品形态参考 |
| [Vladimir-Human/ru-marketplace-mcp](https://github.com/Vladimir-Human/ru-marketplace-mcp) | 269/50 | MIT | 2026-12-28 | 51 家俄/中商店的只读比价 MCP 服务器 | 「比价做成 MCP 工具给 Agent 调用」的新思路，核对其中中国平台覆盖 |
| [DAILtech/PriceDive](https://github.com/DAILtech/PriceDive) | 99/18 | MIT | 2025-10-08 | 淘宝/京东/拼多多价格监控（星数低，需实测） | 国内三平台采集口径的唯一直接样本；先小范围验证可用性与合规边界 |
| [wangdw495/ecommerce-price-analysis](https://github.com/wangdw495/ecommerce-price-analysis) | 57/10 | MIT | 2025-09-10 | 多平台采集+分析+可视化报告（星数低，需实测） | 借鉴其数据模型与报告导出，不直接依赖其采集稳定性 |

> 诚实标注：国内电商（京东/淘宝/拼多多/抖音）没有成熟高星开源比价方案，采集面临反爬与平台条款约束；现实路线是「changedetection/pricebuddy 学监控架构 + 国内平台走官方/合规接口或手动链接比价」，不要指望开箱即用的全网爬虫。

## 8. 免费听歌 / 看视频

| 仓库 | ★/fork | 许可证 | 最近推送 | 学什么 | 怎么用到李俊项目 |
|---|---|---|---|---|---|
| [maotoumao/MusicFree](https://github.com/maotoumao/MusicFree) | 30787/2177 | AGPL-3.0 | 2026-12-26 | 插件化免费音乐播放器（已在用） | 排行榜加载不出的排查入口：看其插件协议与 Issue 区已知问题 |
| [lyswhut/lx-music-mobile](https://github.com/lyswhut/lx-music-mobile) | 20557/2346 | Apache-2.0 | 2026-12-12 | 洛雪音乐移动端（备选方案） | MusicFree 不合用时的备选；音源合法性需自行核对，不用盗版源 |
| [MetrolistGroup/Metrolist](https://github.com/MetrolistGroup/Metrolist) | 16921/1818 | GPL-3.0 | 2026-12-30 | Material YouTube Music 客户端 | 学其播放器 UI 与歌词/队列交互；中文歌覆盖需实测 |
| [anilbeesetti/nextplayer](https://github.com/anilbeesetti/nextplayer) | 5104/455 | GPL-3.0 | 2026-12-29 | 原生安卓视频播放器（Media3） | 本地视频播放、手势、倍速等交互的对照实现 |
| [open-ani/animeko](https://github.com/open-ani/animeko) | 22939/705 | AGPL-3.0 | 2026-12-30 | Kotlin/Compose 一站式追番平台 | Compose 大型 App 的工程组织与弹幕/缓存实现参考 |

> 合规提醒：播放器本身开源合法，但第三方音源/视频源的版权状态参差，只用合法来源，不沉淀盗版源清单。

## 优先学习顺序 Top5

| 顺序 | 学什么 | 理由（对应现有项目） | 验收方式 |
|---|---|---|---|
| 1 | Obtainium + AppUpdate 的自动更新机制 | 直击「一次装好、以后自动更新」最大痛点，多个自研 App 通用 | 给一个自研 App 接入 Release 更新检测，真机验证能下载新版 |
| 2 | backtesting.py + OctoBot 网格逻辑 | 用真实回测验证网格说法，纳指模拟盘立刻能用 | 同一 ETF 数据跑网格参数扫描，产出带数据的结论 |
| 3 | Remotion + edge-tts 流水线 | 财经短视频从手工拼贴升级为数据驱动批量产 | 用真实行情数据生成一条 30 秒样片（曲线+字幕+配音） |
| 4 | 两份免费 LLM API 清单交叉核对 | 免费不绑卡是硬约束，清单已标注绑卡与限速 | 筛出 3 个不绑卡可用额度，实测调用成功 |
| 5 | awesome-muse-skills + SkillOpt | 议事厅能力库的分类与技能验证方法论 | 按其方法把一个现有技能过一遍验证门并入库 |

## 方法与边界

- 检索方式：GitHub 连接器 `search_repositories`，每方向多组关键词、按星数排序、限定 2025-01-01 后有推送；本清单只收真正相关且活跃的仓库，无关刷量仓库已剔除。
- GPL/AGPL 仓库只学思路与架构，不直接抄代码进自研 App 分发；Apache/MIT 可复用但保留版权声明。
- 本文件仅本地保存，未同步 GitHub、未对外发送（按任务要求）。
