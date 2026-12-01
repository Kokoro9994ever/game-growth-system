# 部署说明

## 1. 环境与限制
JDK8或11、Maven3.8+、Tomcat9、MySQL8；JavaEE8 / javax.*。
此项目是Maven WAR，不使用内嵌容器。不要改成Tomcat10或Jakarta依赖。
启动前检查HTTP端口（默认18088）、关闭端口18089及数据库端口均未被占用。

## 2. 获取源码
原远端仓库目前将源码放在game-growth-system-source.zip中；仅克隆原仓库不能直接获得本次修订源码。
本次交付game-growth-system目录即完整Maven源码，或从随附Git bundle恢复：

    git clone game-growth-system.bundle game-growth-system
    cd game-growth-system
    git checkout course-javaee8

该bundle包含本地真实历史，不代表已推送远端。

## 3. MySQL初始化
登录有建库权限的账户，不将密码写进命令参数：

    mysql -h127.0.0.1 -P3306 -uroot -p --default-character-set=utf8mb4
    mysql> source C:/你的目录/game-growth-system/sql/init.sql;

在数据库客户端创建应用账户，必须替换示例密码：

    CREATE USER 'game_growth_app'@'localhost' IDENTIFIED BY 'REPLACE_WITH_STRONG_PASSWORD';
    GRANT SELECT,INSERT,UPDATE,DELETE ON game_growth_system.* TO 'game_growth_app'@'localhost';

如果账户已存在，先检查其权限，按实际情况使用ALTER USER，不能盲目重复CREATE USER。
脚本创建6张表并插入演示数据，不清空已有数据；INSERT IGNORE会保留相同主键的记录，不承担结构迁移。

## 4. 配置
复制config/db.example.properties为config/db.local.properties，填入db.url、db.user、db.password。
当前实验独立实例端口为13316；另一台机器通常为3306，必须按实际修改。
环境变量GAME_DB_URL、GAME_DB_USER、GAME_DB_PASSWORD优先于配置文件。
可使用GAME_CONFIG或-Dgame.config指定配置文件绝对路径。
启动脚本自动指向本项目config/db.local.properties；本地密码文件和.env均被Git忽略。

## 5. 构建
设置JAVA_HOME为JDK8或11，将Maven加入PATH：

    java -version
    mvn -v
    mvn -B clean package

生成target/game-growth-system.war。只有出现BUILD SUCCESS且测试通过，才进入部署。
IDE中需同时设置项目SDK和Maven Runner JRE；共享配置使用JAVA_HOME。

## 6. Windows手动部署（本机已执行验证）
设置JAVA_HOME、CATALINA_HOME后，在项目根目录执行：

    powershell -ExecutionPolicy Bypass -File scripts/start.ps1 -Port 18088

脚本建立runtime/tomcat独立CATALINA_BASE，复制WAR到webapps，保留Tomcat安装目录。
启动脚本会检查JDK和Tomcat主版本。HTTP端口可传参，关闭端口固定为127.0.0.1:18089。
日志在runtime/tomcat/logs，tomcat.pid记录受管进程。

    curl http://localhost:18088/game-growth-system/health
    curl http://localhost:18088/game-growth-system/hello?name=JavaEE8
    powershell -ExecutionPolicy Bypass -File scripts/verify.ps1

浏览器打开http://localhost:18088/game-growth-system/login，使用演示账户验证业务。
验证完停止：

    powershell -ExecutionPolicy Bypass -File scripts/stop.ps1

stop.ps1核对PID与CATALINA_BASE，再请求Tomcat正常关闭，触发Servlet.destroy。
如关闭超时，检查日志和18089端口，不直接按模糊进程名杀掉其他Java程序。

## 7. Linux直接部署（供独立部署者执行，尚未在云端验证）
安装JDK8/11、Tomcat9和MySQL8，完成建库及账户配置。

    export JAVA_HOME=/path/to/jdk8
    export GAME_DB_URL='jdbc:mysql://127.0.0.1:3306/game_growth_system?characterEncoding=UTF-8&serverTimezone=Asia/Shanghai'
    export GAME_DB_USER=game_growth_app
    read -s GAME_DB_PASSWORD
    export GAME_DB_PASSWORD
    mvn -B clean package
    cp target/game-growth-system.war /path/to/tomcat9/webapps/
    /path/to/tomcat9/bin/startup.sh
    curl http://127.0.0.1:8080/game-growth-system/health

## 8. Docker Compose部署（配置已准备，未运行验证）
安装Docker Engine与Compose插件，复制.env.example为.env，更换两个密码。

    docker compose config
    docker compose up -d --build
    docker compose ps
    docker compose logs app
    curl http://localhost:8080/game-growth-system/health
    docker compose down

Dockerfile基于JDK8构建并使用Tomcat9。数据库镜像为MySQL8.4。
SQL脚本只在数据库卷首次创建时自动执行；修改SQL后不会自动迁移已有卷。
停机命令不带-v，避免误删数据库。不要把本地密码文件提交到Git。
容器间主机名用db，不能填localhost。

## 9. 独立访问与配对验收
本次只验证了本机非IDE访问，尚无另一台设备访问或云服务器证据。
需要部署到受控网络，检查防火墙/安全组，并用另一台设备访问真实地址。
截图必须显示实际URL，不能把localhost截图作为另一台设备的证明。
不要直接公开内置演示账号；对外部署前更换账号密码、配置HTTPS并升级密码哈希方案。
搭档按本文件从获取源码开始独立操作，保存环境、命令、输出与问题记录到docs/PAIRING.md。

## 10. 常见问题
- JDK版本不符：java -version和mvn -v必须指向8/11；UnsupportedClassVersionError时重新构建，不只改IDE。
- Tomcat10导致API不匹配：换回Tomcat9，不替换为其他包名。
- 404：检查WAR名、/game-growth-system上下文、Tomcat日志及/hello映射。
- 端口占用：检查18088与18089；不要停止不属于本项目的进程。
- 数据库拒绝连接：检查主机、端口、服务状态、账号授权；先用mysql客户端登录，再查应用日志。
- 健康检查503：应用启动不代表数据库就绪，查看数据库初始化与权限。
- 驱动找不到：确认mysql-connector-j在WAR/WEB-INF/lib，Servlet API为provided。
- JSP标签错误：确认JSTL1.2依赖、taglib URI和Tomcat9环境。
- 中文乱码：统一源文件UTF-8、JSP pageEncoding、Filter请求响应编码、数据库utf8mb4。
- WAR未解压：查看catalina日志及目录权限，检查Host的unpackWARs与autoDeploy。
