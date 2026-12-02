# 游戏角色数值与成长配置管理系统

本分支从用户提供的仓库源码包整理而来，按课程基线改为JavaEE8 / javax.* / JDK8或11 / Tomcat9 / Maven3.8+ / MySQL8。

## 功能
- 管理员登录、退出、会话校验和CSRF保护。
- 角色、属性字典、成长方案的查询、新增、编辑和删除。
- 为角色配置基础属性，为方案配置每级成长值。
- 线性成长计算：基础值 + 每级成长值 × (等级 - 1)，等级范围1～10000。
- /hello演示Servlet生命周期；/health实际检查数据库连接。

## 本地开发
1. 安装JDK8/11、Maven3.8+、Tomcat9、MySQL8。
2. 用IDE打开pom.xml，SDK和Maven运行JRE都设置为JDK8或11。
3. 初始化sql/init.sql，创建专用数据库账户。
4. 复制config/db.example.properties为config/db.local.properties，填写实际配置。
5. 设置JAVA_HOME、CATALINA_HOME，执行mvn clean package。
6. 执行scripts/start.ps1，默认http://localhost:18088/game-growth-system/。
7. 运行scripts/verify.ps1，再运行scripts/stop.ps1停止本项目实例。

完整部署、数据库初始化、故障处理见[DEPLOY.md](DEPLOY.md)。

演示账户admin / Admin@123仅供本地实验；不要直接公开此演示实例。当前旧演示账户使用加盐SHA-256，不等于适合生产的密码方案。

## 分层
src/main/java/com/game/下包含HelloServlet、AppServlet、RoleService、RoleDao、Db、SecurityFilter、HealthServlet及GrowthCalculator。
角色查询和保存通过Controller→Service→DAO→JDBC；其他既有业务仍主要在AppServlet中，尚未全面拆分。
src/main/webapp/WEB-INF/views/使用JSP、JSTL、EL。数据库结构在sql/init.sql。

## 验证
本次验证使用JDK1.8.0_504、Tomcat9.0.123、MySQL8.4.13和Maven3.10.0。
11项单元测试、40项HTTP集成检查通过。实际日志及截图见[提交材料](submission/README.md)，完整清单见[VERIFICATION.md](VERIFICATION.md)。
Docker配置已提供；本机无Docker，未宣称容器运行成功。

## 配对部署验证
2026-12-02，已在本机独立部署搭档项目 [mlztm/lab-equipment-borrowing-system](https://github.com/mlztm/lab-equipment-borrowing-system)，版本 `bd6bc607fe913ccbcc4073b0ad3cf167727cd352`。
使用JDK8、Tomcat9运行原H2版本，完成申请、审批、借出、归还和库存验证；与课程MySQL8基线存在差异。
搭档侧流程按用户提供的已完成前提登记。本仓库附本机独立部署搭档项目的[日志与截图](submission/evidence/partner/)。
命令、问题、评分及证据索引见[docs/PAIRING.md](docs/PAIRING.md)。

## Git记录
本地course-javaee8分支包含本次实际开发提交，作者标记为Codex。
保留实际开发历史；AI辅助说明见docs/AI_RECORD.md。
原仓库：https://github.com/Kokoro9994ever/game-growth-system

## 教师检查入口
- [实验报告与验收证据](submission/README.md)
- [从零部署](DEPLOY.md)
- [数据库结构和演示数据](sql/init.sql)
- [完整源码](src/)及[单元测试](src/test/)
