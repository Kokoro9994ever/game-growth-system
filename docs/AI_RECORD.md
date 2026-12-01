# 本次AI协助记录

工具：Codex桌面助手；本次界面未提供可核验的客户端版本号，不猜测版本。
所有本次改写、脚本、报告均有AI参与，Git作者为Codex。
实验一至三要求纯手工，因此报告只能作为参考与运行记录，不能声称满足纯手工纪律。

## 1. 基线修订
Prompt摘要：按8次JavaEE实验要求整理用户项目，固定javax、Tomcat9、JDK8/11。
AI输出：从用户源码包导入项目，替换Java21专有语法/API，增加HelloServlet。
修改：getFirst→get(0)，箭头switch→传统switch，HexFormat→兼容解析，release21→target1.8。
运行验证：JDK8执行Maven测试；编译后的class主版本为52；Tomcat9真实运行。
冲突说明：发现的是既有源码的Java21配置与课程基线冲突，不伪称成历史上AI主动建议升级。

## 2. 分层与校验
Prompt摘要：把角色列表与新增按Controller、Service、DAO分层。
AI输出：RoleDao、RoleService及Servlet调用改写。
审查修改：新增名称/编码/稀有度校验，搜索长度限制，拒绝空数据库密码。
运行验证：Service单元测试、真实新增、重复编码409、空名称400、40项HTTP集成检查。
说明：本轮由AI执行审查修改，尚无学生本人逐行审查证明。

## 3. 部署
Prompt摘要：准备Tomcat9/JDK8的可复现部署与故障记录。
AI输出：Dockerfile、compose.yaml、DEPLOY.md及本地启动验证脚本。
采纳：独立CATALINA_BASE，不改已有Tomcat安装；外置数据库配置。
修正：默认系统java为21，不适用课程，显式使用已安装的JDK8。
验证：本地WAR部署与健康检查；无Docker运行时，容器和另一设备访问未验证。

## 技术冲突记录
真实发现：系统默认JDK21、既有pom release21、getFirst/HexFormat等API均超出8/11基线。
处置：改写并使用JDK8构建运行。
未发生：没有把不存在的AI升级建议、人工拒绝对话或搭档讨论写成已发生。
如果教师要求必须是实际AI错误建议案例，现有环境冲突记录不能替代，该项仍待补真实材料。
