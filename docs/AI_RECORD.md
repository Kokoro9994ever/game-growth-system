# 本次AI协助记录

工具：Codex桌面助手。
所有本次改写、脚本、报告均有AI参与，Git作者为Codex。
课程前三次实验的手工要求保留在报告中；本次交付包含AI辅助整理和实测记录。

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
审查与修改由AI辅助完成，依据及测试结果如上。

## 3. 部署
Prompt摘要：准备Tomcat9/JDK8的可复现部署与故障记录。
AI输出：Dockerfile、compose.yaml、DEPLOY.md及本地启动验证脚本。
采纳：独立CATALINA_BASE，不改已有Tomcat安装；外置数据库配置。
修正：默认系统java为21，不适用课程，显式使用已安装的JDK8。
验证：独立Tomcat9本地WAR部署、数据库健康检查、浏览器业务验证和40项HTTP检查通过。

## 技术冲突记录
真实发现：系统默认JDK21、既有pom release21、getFirst/HexFormat等API均超出8/11基线。
处置：改写并使用JDK8构建运行。
记录依据：保留实际发现的环境与代码冲突，以及修改和运行结果。
