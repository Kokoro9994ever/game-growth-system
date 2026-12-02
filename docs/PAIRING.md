# 配对部署验证

## 2026-12-02：在本机独立部署搭档项目
- 本人项目：游戏角色数值与成长配置管理系统。
- 搭档项目：实验室设备借用系统。
- 搭档仓库：https://github.com/mlztm/lab-equipment-borrowing-system
- 实测版本：`bd6bc607fe913ccbcc4073b0ad3cf167727cd352`。
- 环境：Windows 11、JDK 1.8.0_504、Maven 3.10.0、Tomcat 9.0.123。
- 数据库：原项目 H2 2.1.214；与课程要求 MySQL8 不符，未改搭档源码迁移数据库。
- 源码获取：git clone 因连接重置失败，使用 GitHub 官方 API 归档替代；逐文件 Git blob SHA-1 核对通过。
- 运行目录：D:/CodexJavaEEPartner；独立 CATALINA_BASE、数据目录和端口，没有合并到本人项目。
- 访问：http://127.0.0.1:18090/lab-equipment-borrowing-system/login.action
- 结果：JDK8 构建成功、原 verify.ps1 通过；学生申请→管理员审批→借出→学生归还完整流程通过；示波器库存 8→7→8；非法日期被拒绝。
- 证据：交付目录 `证据/搭档项目/`，包含原 README、commit、构建日志、启动命令、Tomcat 日志、验证输出和12张真实页面截图。
- 源码：下载的52个文件全部与远端 Git blob 核对，未修改。代码、配置和资源文件总数以 source-integrity.txt 为准。

## 文档复现评价
仓库未提供独立 DEPLOY.md，本次依据 README 和 scripts 操作。对现有部署说明评分3/5：构建、WAR、账号、URL和H2路径都能找到，但Tomcat实际启动步骤不完整，JDK/Maven版本范围过宽，也缺少完整的独立实例和目录权限说明。

建议：
1. 新建DEPLOY.md，明确实际验证的JDK、Maven、Tomcat版本；说明MySQL课程基线与当前H2的差异。
2. 补充JAVA_HOME/PATH、Tomcat启动与停止命令、端口冲突处理，以及CATALINA_HOME和CATALINA_BASE的区别。
3. 把lab.db.url写成绝对路径示例，解释相对路径随工作目录变化，并说明首次自动建表和默认账号生成位置。

## 使用反馈
学生提交申请后能查看状态，管理员可以审批并借出，学生归还后库存恢复，流程可理解。
实际日期校验失败后，学号、日期和原因未保留，用户需要重填；同一错误在页面出现两次。建议保留已填内容并合并提示。
申请人输入框可以编辑，但服务端实际使用登录用户姓名。建议改为只读，避免误以为能代他人申请。
以上反馈来自本机实际使用，尚未发送给搭档，也没有虚构搭档答复。

## AI辅助记录
Prompt：按搭档现有README独立部署JavaEE8/Tomcat9项目，保留源码，记录卡点、流程和真实证据。
AI建议：独立CATALINA_BASE、18090/18091端口，并通过lab.db.url指定绝对数据库路径；git clone失败时用官方API归档并核对摘要。
处置：运行配置放在仓库外，未修改源码；保留原H2，不把MySQL兼容模式写成MySQL8。
验证：BUILD SUCCESS；原verify通过；借用归还及库存检查通过；Servlet依赖为javax，运行容器为Tomcat9。
本轮由AI执行部署和验证，没有冒充本人逐行手工审查。

## 双向状态
- 本机部署搭档项目：成功（原H2版本）；Git克隆环节使用了归档替代，MySQL课程基线仍未满足。
- 搭档部署本人项目：未确认。仓库地址不能证明搭档已经部署本项目，仍需对方独立环境和截图、issue或签名证据。
- 搭档姓名未提供，沿用GitHub账号mlztm，不推测姓名。
