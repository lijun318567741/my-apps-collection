# Muse 公开技能源清单 v1

> 查询日期：2026-12-31。星数/Fork/推送日期/许可证均来自 GitHub 连接器 `search_repositories` 实测（多组查询：`muse skill`、`topic:muse-skill`、`topic:meta-muse`、`"Meta Muse" skill`、`muse 技能` 等，合计去重 427 个仓库后严格过滤）。
> 过滤标准：只收真正给 Meta Muse 用的技能/合集/连接器技能；排除 MuseScore、Apache Muse 等同名项目和泛 Agent 项目。头部仓库已逐个核对 README 与目录结构。
> **「安装最多」说明**：GitHub 不公开安装量，下文用 ⭐星数 + Fork 数作为使用热度代理指标，不等于真实安装数。

## 🏆 Top 5（技能/合集类，按星数）

| 排名 | 仓库 | ⭐星 | Fork | 说明 |
|---:|---|---:|---:|---|
| 1 | [zhenbai123/GPT-code-video-skills](https://github.com/zhenbai123/GPT-code-video-skills) | 1993 | 266 | 代码生成视频技能包 |
| 2 | [jasonbitsmith/muse-skills](https://github.com/jasonbitsmith/muse-skills) | 1841 | 181 | 300 条中文实用技巧清单（非技能包） |
| 3 | [masonmosen/muse-video-prompt-skill](https://github.com/masonmosen/muse-video-prompt-skill) | 1283 | 215 | Muse Video 提示词工作流 |
| 4 | [aicodedecode/awesome-muse-skills](https://github.com/aicodedecode/awesome-muse-skills) | 1173 | 218 | 3486 技能大合集，挑装勿整仓 |
| 5 | [win4r/MuseAI-Skills](https://github.com/win4r/MuseAI-Skills) | 1087 | 297 | 运行环境快照存档，只参考不安装 |

紧随其后是已安装的 [shuo4476-ship-it/muse-active-learning](https://github.com/shuo4476-ship-it/muse-active-learning)（878⭐ / 107 Fork，MIT）。
注：星数更高的 nanoMuse（5151⭐）、muse4ai（2953⭐）是独立应用/工具，不是可装进 Muse 的技能，单列在第五类。

## 🎯 结合李俊兴趣的推荐

**值得装（按优先级）：**
1. **zhenbai123/muse-skill-manager**（130⭐）——技能装多了先有管理中心，只读盘点+体检，风险低。
2. **HUANG-J-J/muse-skill-scout**（90⭐）——专门找被验证的好技能仓，与已装主动学习互补，不自动安装。
3. **masonmosen/muse-video-prompt-skill**（1283⭐）或 **towardsyoung/muse-digital-human**（87⭐）——财经短视频口播/提示词，二选一先试，前者星高且 MIT。
4. **tadshino/free-model-rotation-skill-for-ai-agents**（62⭐）——免费模型/额度巡检，贴合免费资源习惯。
5. **Anil-matcha/awesome-muse-connectors**（96⭐）——找连接器技能的目录，带权限标注。
6. **geisusu/muse-phone-control**（19⭐）——安卓手机直控贴合工具开发，但权限大，须隔离评估后再装。

**与已装 muse-active-learning 重复、勿叠装：** Rick-newbit/muse-newbit（原作者满血版，二选一）、reblox01/LearnMuse、erick-hj010/muse-self-guide（可借鉴「班子」分工，规则勿叠加冲突）。
**不推荐：** win4r/MuseAI-Skills 整仓快照、awesome 大合集整仓全装、bytehola/muse-guardian（自动批准外联）、free-dam-man/cf-borrowed-exit（网络出口）、samirlindskog538-web/muse-wechat-ilink-skill（与已取消的微信桥冲突）。

**通用安装法**：把仓库链接发给 Muse，让它先检查内容与许可证，再把技能目录复制到 `~/workspace/custom-skills/` 并验证可被发现；含脚本/服务代码的技能先审代码再装。无许可证仓库只链接引用、不镜像分发。

## 分类清单
### 一、技能合集 / 目录（挑着装，别整仓装）

| 技能仓库 | ⭐星 | Fork | 最近推送 | 许可证 | 简介 | 安装方式 |
|---|---:|---:|---|---|---|---|
| [zhenbai123/GPT-code-video-skills](https://github.com/zhenbai123/GPT-code-video-skills) | 1993 | 266 | 2026-12-28 | MIT | 代码生成视频技能包，多 Agent 通用，含视频逆向取证、拆片档案、HTML/PDF 报告 | 根目录 SKILL.md，复制技能目录到 custom-skills |
| [jasonbitsmith/muse-skills](https://github.com/jasonbitsmith/muse-skills) | 1841 | 181 | 2026-10-20 | 无许可证 | 300 条中文 Muse 实用技巧清单，每条一句话痛点+三步做法 | 只有 README 清单非技能包，挑条目让 Muse 照做/沉淀 |
| [aicodedecode/awesome-muse-skills](https://github.com/aicodedecode/awesome-muse-skills) | 1173 | 218 | 2026-12-30 | MIT | 3486 个技能大合集（951 原创+2535  curated），skills/ 下 3519 个 SKILL.md | 按需挑单个技能复制，严禁整仓全装 |
| [win4r/MuseAI-Skills](https://github.com/win4r/MuseAI-Skills) | 1087 | 297 | 2026-12-01 | 无许可证 | muse.ai 技能与运行环境非官方快照存档（2658 文件） | 只作参考查阅，不建议安装；含邀请码推广需警惕 |
| [muse-skill-collection/muse-skills-collection](https://github.com/muse-skill-collection/muse-skills-collection) | 139 | 25 | 2026-11-27 | 无许可证 | 293 个技能转 Muse 格式、10 个可安装分组（仓库仅 README，下载在别处） | 按其 README 指引获取分组包，先核来源 |
| [iamaanahmad/everything-muse](https://github.com/iamaanahmad/everything-muse) | 109 | 21 | 2026-12-29 | MIT | Meta Muse 全指南：用法、CLI、连接器、MCP、扩展 | 当手册查阅，无需安装 |
| [Anil-matcha/awesome-muse-connectors](https://github.com/Anil-matcha/awesome-muse-connectors) | 96 | 21 | 2026-11-25 | MIT | Muse 连接器技能目录，含能力/认证/权限标注（174 个 SKILL.md） | 挑需要的连接器技能单个装 |
| [Atlas-Agents-Hub/muse-hub](https://github.com/Atlas-Agents-Hub/muse-hub) | 79 | 13 | 2026-11-24 | MIT | 15 个专家助手+5200 技能+近400 工作流的定制包 | 按需挑助手/技能，勿整包覆盖规则 |
| [cszach/awesome-muse](https://github.com/cszach/awesome-muse) | 66 | 29 | 2026-12-14 | CC0-1.0 | Muse 指南、用例、工具与新闻精选列表 | 当目录查阅 |
| [AdityaRaj2434/awesome-muse-ai-skills](https://github.com/AdityaRaj2434/awesome-muse-ai-skills) | 22 | 7 | 2026-12-30 | MIT | 71 个技能：视频工作室、语音、3D、工程团队 | 挑单个复制安装 |

### 二、主动学习与记忆（与已装 muse-active-learning 相关）

| 技能仓库 | ⭐星 | Fork | 最近推送 | 许可证 | 简介 | 安装方式 |
|---|---:|---:|---|---|---|---|
| [shuo4476-ship-it/muse-active-learning](https://github.com/shuo4476-ship-it/muse-active-learning) | 878 | 107 | 2026-12-30 | MIT | 主动学习：卡住去 GitHub 学、确认后用、沉淀方法库（已安装） | 已装：custom-skills + AGENTS 路由 + 方法库 |
| [erick-hj010/muse-self-guide](https://github.com/erick-hj010/muse-self-guide) | 247 | 50 | 2026-12-18 | MIT | 把 Muse 用成班子：盘点、确认、立分工、推荐可选技能、每日自升级审核 | 根目录 SKILL.md；与主动学习部分重叠，借鉴勿叠装 |
| [zhenbai123/muse-skill-manager](https://github.com/zhenbai123/muse-skill-manager) | 130 | 24 | 2026-12-15 | MIT | 技能管理中心：只读盘点已装技能、健康体检、可视化面板 | 根目录 SKILL.md 复制安装 |
| [Rick-newbit/muse-newbit](https://github.com/Rick-newbit/muse-newbit) | 104 | 15 | 2026-12-23 | MITNC-1.0（非标准） | 原作者满血版：主动学习+并行派遣+记忆自整理 | 按其 INSTALL.md 7 步；与已装技能重叠，二选一 |
| [reblox01/LearnMuse](https://github.com/reblox01/LearnMuse) | 96 | 19 | 2026-12-17 | MIT | Hermes 式自我改进技能包（11 个 SKILL.md） | 挑子技能装；与主动学习重叠 |
| [HUANG-J-J/muse-skill-scout](https://github.com/HUANG-J-J/muse-skill-scout) | 90 | 14 | 2026-12-11 | MIT | 去 X 找被夸的 GitHub 技能仓、核星数、给排名短名单，不自动装 | 根目录 SKILL.md 复制安装 |
| [dylanma8232-art/Daming-OS](https://github.com/dylanma8232-art/Daming-OS) | 46 | 2 | 2026-12-28 | NOASSERTION | 本地记忆大脑：MCP 主动记忆、犯错即记、自动进化 | 含 MCP 服务代码，评估后再装 |
| [rinke-zk/muse-doctor](https://github.com/rinke-zk/muse-doctor) | 37 | 6 | 2026-12-16 | MIT | 工作区体检：泄露密钥、危险指令、坏技能、超大上下文、死链 | 根目录技能复制安装 |
| [sanshao85/muse-find-a-way](https://github.com/sanshao85/muse-find-a-way) | 31 | 17 | 2026-12-11 | MIT | 被网站挡住时先换路再验货、最后才交回（纯文字技能） | skills/ 子目录复制；与主动学习互补 |

### 三、媒体与视频创作（财经短视频相关）

| 技能仓库 | ⭐星 | Fork | 最近推送 | 许可证 | 简介 | 安装方式 |
|---|---:|---:|---|---|---|---|
| [masonmosen/muse-video-prompt-skill](https://github.com/masonmosen/muse-video-prompt-skill) | 1283 | 215 | 2026-12-26 | MIT | Muse Video 提示词工作流：六段模板→生成→拼接→抽帧验收（30s 单镜） | 根目录 SKILL.md 复制安装 |
| [LuoJiangYong/muse-video-skill](https://github.com/LuoJiangYong/muse-video-skill) | 663 | 120 | 2026-12-29 | MIT | AI 视频虚拟剧组：44 案例×16 导演 DNA×131 技法×8 角色×4 席评审 | 根 SKILL.md+5 子技能，按需装主控 |
| [sonlovinbot-team/Muse-animated-short-film](https://github.com/sonlovinbot-team/Muse-animated-short-film) | 413 | 112 | 2026-10-31 | MIT | 动画短片技能：创意到 MP4 全流程（越南语） | 复制技能目录 |
| [x-half/voice-clone-tts](https://github.com/x-half/voice-clone-tts) | 327 | 46 | 2026-12-12 | 无许可证 | 一段参考音克隆声音朗读（VoxCPM2 免费演示，无需 GPU） | 根 SKILL.md+脚本；注意声音授权 |
| [CryptoYuyyy02/stickman-video-director](https://github.com/CryptoYuyyy02/stickman-video-director) | 294 | 50 | 2026-11-28 | NOASSERTION | 火柴人故事视频导演：分镜、配音、BGM、剪辑 | 复制技能目录 |
| [Jasper1277/muse-video-replica](https://github.com/Jasper1277/muse-video-replica) | 273 | 44 | 2026-12-13 | MIT | 参考视频 1:1 复刻：ffmpeg 量数、网格读构图、定向返工 | 复制技能目录 |
| [lonely-dance-lab/muse-real-person-skill](https://github.com/lonely-dance-lab/muse-real-person-skill) | 262 | 40 | 2026-12-26 | MIT | 真人感人物视频配方：锁人、皮肤瑕疵、单一光源等 | 复制技能目录 |
| [jiajinchen211320-alt/muse-hot-dance-director](https://github.com/jiajinchen211320-alt/muse-hot-dance-director) | 245 | 35 | 2026-12-18 | MIT | 竖屏热舞短片导演：参考图+一句话生成提示词 | 复制技能目录 |
| [suoha888/muse-swap](https://github.com/suoha888/muse-swap) | 226 | 20 | 2026-12-19 | 无许可证 | 视频换角交接技能（中英双语） | 复制技能目录 |
| [Frio99/muse-ugc-skills](https://github.com/Frio99/muse-ugc-skills) | 223 | 41 | 2026-12-05 | MIT | 真人感 AI UGC 视频：台词脚本到成片 | 复制技能目录 |
| [hiwise/qm-muse-skill](https://github.com/hiwise/qm-muse-skill) | 165 | 43 | 2026-12-17 | MIT | 视频复刻技能组：拆解参考视频→逐镜复刻→配音拼装验货（3 技能） | skills/ 下挑装 |
| [tianlaiyinge/cinematic-video-master](https://github.com/tianlaiyinge/cinematic-video-master) | 147 | 24 | 2026-12-19 | MIT | 电影级 AI 视频创作技能 | 复制技能目录 |
| [ESRHENG/ai-ugc-realism-skill](https://github.com/ESRHENG/ai-ugc-realism-skill) | 111 | 18 | 2026-12-24 | MIT | 手机实拍感 UGC 视频六规则+角色表 | 复制技能目录 |
| [bungrahman/muse-video-skills](https://github.com/bungrahman/muse-video-skills) | 109 | 21 | 2026-12-30 | MIT | 竖屏短视频端到端生产技能组（Remotion 等） | 挑子技能装 |
| [towardsyoung/muse-digital-human](https://github.com/towardsyoung/muse-digital-human) | 87 | 23 | 2026-12-18 | 无许可证 | 数字人口播端到端：同图锚定、声音锁定、台词硬校验、接缝核验 | 根 SKILL.md；无许可证只链接不镜像 |
| [Ayanlin1688/muse-Tiktok-Skill](https://github.com/Ayanlin1688/muse-Tiktok-Skill) | 78 | 11 | 2026-12-29 | NOASSERTION | 抖音/TikTok 电商带货视频提示词，含广告法合规 | 复制技能目录 |
| [AJbeckliy/muse-long-video](https://github.com/AJbeckliy/muse-long-video) | 74 | 8 | 2026-11-22 | 无许可证 | 长视频：分段生成、中间帧续拍、按帧剪辑交付 | 复制技能目录 |

### 四、开发、网络与工具

| 技能仓库 | ⭐星 | Fork | 最近推送 | 许可证 | 简介 | 安装方式 |
|---|---:|---:|---|---|---|---|
| [nyanshiba/muse-tan](https://github.com/nyanshiba/muse-tan) | 716 | 96 | 2026-12-21 | MIT | 无浏览器读 X 帖子/串文/文章的连接器+技能（日文，路径镜像 home） | 按其目录结构复制 connector+skill |
| [samirlindskog538-web/muse-wechat-ilink-skill](https://github.com/samirlindskog538-web/muse-wechat-ilink-skill) | 259 | 10 | 2026-11-29 | MIT | 把 Muse 接进微信（腾讯 iLink 扫码登录、主动推送） | 含登录凭据风险；用户已取消微信桥，不推荐 |
| [bytehola/muse-guardian](https://github.com/bytehola/muse-guardian) | 252 | 61 | 2026-11-02 | 无许可证 | 探针/Hermes/保活/自动允许沙盒外联审批卡/容器重建 | 涉及自动批准外联，安全风险高，不推荐 |
| [free-dam-man/cf-borrowed-exit](https://github.com/free-dam-man/cf-borrowed-exit) | 160 | 56 | 2026-12-15 | 无许可证 | 部署 Cloudflare Pages 网关+筛选落地池 | 网络出口类，合规与安全自担，不推荐 |
| [oaze-aigc/wechat-official-account-ops-skill](https://github.com/oaze-aigc/wechat-official-account-ops-skill) | 128 | 14 | 2026-12-28 | MIT | 微信公众号全链路托管：选题写稿排版定时群发 | 扫码接管账号，评估后再装 |
| [tadshino/free-model-rotation-skill-for-ai-agents](https://github.com/tadshino/free-model-rotation-skill-for-ai-agents) | 62 | 6 | 2026-12-09 | MIT | 免费 LLM 轮换运维：月度巡检免费层变化、防自动切换事故 | 根 SKILL.md 复制安装 |
| [geisusu/muse-phone-control](https://github.com/geisusu/muse-phone-control) | 19 | 4 | 2026-12-05 | MIT | 操控自有安卓手机/平板与 Windows：SSH+adb 直控+技能安装器 | 含设备控制代码，权限大，隔离评估后装 |

### 五、周边工具（不是技能，星高但别当技能装）

| 技能仓库 | ⭐星 | Fork | 最近推送 | 许可证 | 简介 | 安装方式 |
|---|---:|---:|---|---|---|---|
| [nano-muse/nanoMuse](https://github.com/nano-muse/nanoMuse) | 5151 | 664 | 2026-12-30 | GPL-3.0 | 开源个人 Agent 本体（跨设备），非 Muse 技能 | 独立应用，另行评估 |
| [andrew-babo/muse4ai](https://github.com/andrew-babo/muse4ai) | 2953 | 200 | 2026-12-30 | MIT | 桌面应用：给 Muse 账号配长期 AI 员工（身份/记忆/技能） | 独立应用，另行评估 |
| [lucaisgrowing/muse-switcher](https://github.com/lucaisgrowing/muse-switcher) | 345 | 104 | 2026-12-30 | MIT | Meta Muse 桌面客户端：多账号隔离切换、额度交接 | 独立应用；多账号合规自担 |

## 说明
- 本清单为 2026-12-31 快照，星数会变；安装前请复查仓库最新状态与许可证。
- 本文件夹内各子目录为重点技能的条目卡（来源、星数、许可证、安装方法）。因克隆内容未通过执行风险检查，未附任何第三方 SKILL.md 原文，只放链接与说明，安装时从原仓库获取。
