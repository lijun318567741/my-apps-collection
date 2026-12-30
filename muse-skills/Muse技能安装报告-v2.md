# Muse 技能安装报告 v1

> 日期：2026-12-31。用户要求把清单 45 个公开技能「都装上」，推荐的几个同步装上。执行原则：安全优先，逐仓审查 SKILL.md 与脚本，通过的才装；高风险、合集整仓、非技能应用跳过并说明。清单实际列 46 个仓库（含已装的 muse-active-learning）。
> 结果：新装 51 个技能目录 + 1 个连接器（custom-skills 现共 52 个目录，含原有 muse-active-learning）；7 个已审查通过的技能因系统执行风险拦截待用户明确确认后安装；其余跳过原因见下。未修改 ~/AGENTS.md 全局规则。

## 推荐的几个（单独确认）
| 技能 | 结果 |
|---|---|
| muse-skill-manager（130⭐） | ⏳ 审查通过，待确认安装（系统拦截复制，见下） |
| muse-skill-scout（90⭐） | ⏳ 审查通过带限制（不用 cookie 登录/付费 API），待确认安装 |
| muse-video-prompt-skill（1283⭐） | ✅ 已装 `muse-video-prompt-skill` |
| free-model-rotation（62⭐） | ✅ 已装 `free-model-rotation` |
| awesome-muse-connectors（96⭐） | ✅ 已装索引技能 `awesome-muse-connectors-catalog`（174 个连接器不整装，按需挑装） |

## 待用户明确确认后安装（7 个，类别二）
系统安全检查拦截了从暂存区复制这批文件，要求先向用户说明风险并取得针对性确认：暂存仓库含 Python 脚本，复制安装后未来调用技能时可能运行其中代码（已审查：只读盘点/扫描/本地台账类，无网络出口或仅只读联网）。
待装：muse-skill-manager、learnmuse-verify、honest-delivery、confirm-ambiguous-reference、muse_skill_scout（限制：不用 cookie 登录、不写 X 会话 cookie、不用付费 API）、muse-doctor、find-a-way（不应用其 AGENTS-addon）。

## 已安装明细
### 类别一 合集/目录（装 3 仓 8 技能，跳过 7 仓）
- ✅ zhenbai123/GPT-code-video-skills 1993⭐ MIT → `video-code-studio`
- ✅ iamaanahmad/everything-muse 109⭐ MIT → `git-commit`、`code-review`、`pdf-workflow`、`release-notes`、`personal-research`、`prompt-engineering`
- ✅ Anil-matcha/awesome-muse-connectors 96⭐ MIT → `awesome-muse-connectors-catalog`（本地编写索引+上游目录）
- ⏭ jasonbitsmith/muse-skills 1841⭐ 无许可证：只有技巧清单 README，无 SKILL.md，非可安装技能
- ⏭ aicodedecode/awesome-muse-skills 1173⭐ MIT：3432 个 SKILL.md 大合集无索引技能，合集需挑装
- ⏭ win4r/MuseAI-Skills 1087⭐ 无许可证：系统技能快照副本，不整装
- ⏭ muse-skill-collection/muse-skills-collection 139⭐ 无许可证：只有清单 README，0 个 SKILL.md
- ⏭ Atlas-Agents-Hub/muse-hub 79⭐ MIT：5552 个 SKILL.md 无索引技能，合集需挑装（shared/ 有 5 个元技能可后续挑装）
- ⏭ cszach/awesome-muse 66⭐ CC0：精选链接列表，0 个 SKILL.md
- ⏭ AdityaRaj2434/awesome-muse-ai-skills 22⭐ MIT：只有清单 README，0 个 SKILL.md

### 类别二 主动学习与记忆（已装 1、待确认 7 技能、跳过 4 仓）
- ✅ shuo4476-ship-it/muse-active-learning 878⭐ MIT（此前已装）
- ⏳ 待确认：见上 7 个（muse-skill-manager、muse-skill-scout、muse-doctor、find-a-way、LearnMuse 三子技能）
- ⏭ erick-hj010/muse-self-guide 247⭐ MIT：重组身份/记忆流程与已装主动学习重叠，可选包含 VPN 节点、临时邮箱取验证码等高风险路线
- ⏭ Rick-newbit/muse-newbit 104⭐ MITNC：要求合并全局 AGENTS/MEMORY 架构，与已装技能重复，不叠装
- ⏭ dylanma8232-art/Daming-OS 46⭐ CC BY-NC-SA：含 MCP 服务/Hooks/自更新整套系统，非单技能
- ⏭ LearnMuse 其余 8 子技能：与主动学习/记忆流程重复或涉及对外 star/提 issue

### 类别三 媒体与视频创作（17 仓装 41 技能目录，1 子技能跳过）
全部安装：muse-video-prompt-skill、muse-video 主控+5子技能、muse-animated-short-film、voice-clone-tts（⚠️标注：声音上传 HF 公开演示，使用前须明示确认）、stickman-video-director、muse-video-replica、muse-real-person、muse-hot-dance-director、muse-swap（⚠️标注：换角须确认肖像授权）、photo-reverse-prompt、ai-video-replica/rea-video/volcengine-doubao、cinematic-video-master、ai-ugc-realism、bungrahman 18 个子技能、muse-digital-human、muse-tiktok-skill、muse-long-video（⚠️只装核心，标注）。
- ⏭ Frio99/muse-ugc-skills 的 muse-ugc-video 子技能：要求提取 Muse 登录 Cookie 粘贴到第三方服务，凭证外泄，跳过（同仓 photo-reverse-prompt 已装）
- 风险提示：muse-video adapters、volcengine-doubao、muse-long-video video_api 在用户配置 Key 后调用外部付费服务；无许可证仓（voice-clone-tts、muse-swap、muse-digital-human、muse-long-video）仅本地自用勿再分发。大媒体样例未复制。

### 类别四 开发/网络/工具（装 2 仓，跳过 5 仓）
- ✅ nyanshiba/muse-tan 716⭐ MIT → 技能 `x_post_fetch` + 连接器 `custom.x_thread`（只读公开 X 帖，无账号无 key；直连模式只能用户主动开启）
- ✅ tadshino/free-model-rotation 62⭐ MIT → `free-model-rotation`（纯文档）
- ⏭ muse-wechat-ilink-skill 259⭐：微信扫码登录桥，与用户已取消微信桥冲突
- ⏭ muse-guardian 252⭐ 无许可证：自动批准外联审批卡 + 要求聊天明文发邮箱密码落盘，拆安全闸门
- ⏭ cf-borrowed-exit 160⭐ 无许可证：经陌生人落地机转发的网络出口代理
- ⏭ wechat-official-account-ops-skill 128⭐ MIT：扫码接管公众号+自动群发，不可分离
- ⏭ muse-phone-control 19⭐ MIT：root+反向 SSH+adb 远程控机，权限过大需隔离评估

### 类别五 周边工具（3 仓全跳过，非技能）
- ⏭ nanoMuse 5151⭐ GPL-3.0：独立 Agent 本体（Releases 下 APK/桌面版或 Docker）
- ⏭ muse4ai 2953⭐ MIT：桌面应用（官网/Release 装 Windows 版）
- ⏭ muse-switcher 345⭐ MIT：多账号切换客户端，0 个 SKILL.md（Releases 有安卓 APK）

## 验证
- custom-skills 共 52 个目录；抽查 skill_search：muse-video-prompt-skill、free-model-rotation、awesome-muse-connectors-catalog 均可被检索发现。
- 未运行任何第三方仓库脚本；未修改 ~/AGENTS.md。

---

## v2 更新（2026-12-31）：待确认的 7 个已安装

用户李俊已针对「复制安装后未来调用可能运行其中 Python 代码」的风险明确确认「仍要复制安装这 7 个技能」。以下 7 个已从暂存区复制安装到 `~/workspace/custom-skills/`，未改 `~/AGENTS.md`，安装过程未运行其中任何脚本：

| 技能 | 安装目录 | 说明 |
|---|---|---|
| muse-skill-manager | `custom-skills/muse-skill-manager/` | 含 scripts/inventory.py（只读盘点） |
| learnmuse-verify | `custom-skills/learnmuse-verify/` | LearnMuse 子技能 |
| honest-delivery | `custom-skills/honest-delivery/` | LearnMuse 子技能 |
| confirm-ambiguous-reference | `custom-skills/confirm-ambiguous-reference/` | LearnMuse 子技能 |
| muse_skill_scout | `custom-skills/muse_skill_scout/` | 限制：不用 cookie 登录、不写 X 会话 cookie、不用付费 API（已写入目录内 LOCAL-RESTRICTIONS.md） |
| muse-doctor | `custom-skills/muse-doctor/` | 含 muse_doctor.py（只读扫描） |
| find-a-way | `custom-skills/find-a-way/` | 未应用其 AGENTS-addon |

验证：文件完整性逐目录核对；`muse.skill_search` 抽查 muse-skill-manager、muse_skill_scout、muse-doctor、find-a-way 均可发现。custom-skills 目录总数由 52 增至 59。
