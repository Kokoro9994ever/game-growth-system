param([string]$TomcatHome=$env:CATALINA_HOME,[string]$JavaHome=$env:JAVA_HOME,[int]$Port=18088,[switch]$Foreground)
$ErrorActionPreference='Stop'
$project=Split-Path $PSScriptRoot -Parent
if(-not $JavaHome){throw 'Set JAVA_HOME to JDK 8/11 or pass -JavaHome.'}
if(-not $TomcatHome){throw 'Set CATALINA_HOME to Tomcat 9 or pass -TomcatHome.'}
if(-not(Test-Path "$JavaHome\bin\java.exe")){throw 'JDK 8/11 not found; pass -JavaHome.'}
if(-not(Test-Path "$TomcatHome\bin\catalina.bat")){throw 'Tomcat 9 not found; pass -TomcatHome.'}
$versionInfo=New-Object System.Diagnostics.ProcessStartInfo
$versionInfo.FileName=Join-Path $JavaHome 'bin\java.exe'
$versionInfo.Arguments='-version'
$versionInfo.UseShellExecute=$false
$versionInfo.CreateNoWindow=$true
$versionInfo.RedirectStandardError=$true
$versionInfo.RedirectStandardOutput=$true
$versionProcess=[Diagnostics.Process]::Start($versionInfo)
$javaVersion=$versionProcess.StandardError.ReadToEnd()+$versionProcess.StandardOutput.ReadToEnd()
$versionProcess.WaitForExit()
if($javaVersion -notmatch 'version "(1\.8\.|11\.)'){throw 'Course runtime requires JDK 8 or 11.'}
$tomcatVersion=(& "$JavaHome\bin\java.exe" -cp "$TomcatHome\lib\catalina.jar" org.apache.catalina.util.ServerInfo | Out-String)
if($tomcatVersion -notmatch 'Apache Tomcat/9\.'){throw 'Course runtime requires Tomcat 9.'}
$war=Join-Path $project 'target\game-growth-system.war'
if(-not(Test-Path $war)){throw 'Build first: .\scripts\build.ps1'}
$config=Join-Path $project 'config\db.local.properties'
if(-not(Test-Path $config) -and -not $env:GAME_DB_PASSWORD){throw 'Copy config/db.example.properties to config/db.local.properties and set DB credentials first.'}
$base=Join-Path $project 'runtime\tomcat'
$server=Join-Path $base 'conf\server.xml'
if(Test-Path $server){$listen=Get-NetTCPConnection -State Listen -LocalPort $Port -ErrorAction SilentlyContinue;if($listen){throw "Port $Port is already in use. Stop the running server or choose -Port."}}
foreach($dir in @('conf','logs','temp','webapps','work','bin')){New-Item -ItemType Directory -Force (Join-Path $base $dir)|Out-Null}
Copy-Item "$TomcatHome\conf\*" "$base\conf" -Force
$xml=[IO.File]::ReadAllText($server).Replace('port="8080"',"port=`"$Port`"").Replace('port="8005"','port="18089" address="127.0.0.1"')
[IO.File]::WriteAllText($server,$xml,[Text.UTF8Encoding]::new($false))
Copy-Item $war "$base\webapps\game-growth-system.war" -Force
$env:JAVA_HOME=$JavaHome;$env:JRE_HOME=$JavaHome;$env:CATALINA_HOME=$TomcatHome;$env:CATALINA_BASE=$base
$env:CATALINA_OPTS="-Dfile.encoding=UTF-8 -Dgame.config=`"$config`""
if($Foreground){& "$TomcatHome\bin\catalina.bat" run;exit $LASTEXITCODE}
$java=Join-Path $JavaHome 'bin\java.exe'
$cp="$TomcatHome\bin\bootstrap.jar;$TomcatHome\bin\tomcat-juli.jar"
$args=@('-Dfile.encoding=UTF-8',"`"-Dgame.config=$config`"","`"-Dcatalina.home=$TomcatHome`"","`"-Dcatalina.base=$base`"","`"-Djava.io.tmpdir=$base\temp`"",'-Djava.util.logging.manager=org.apache.juli.ClassLoaderLogManager',"`"-Djava.util.logging.config.file=$base\conf\logging.properties`"",'-classpath',"`"$cp`"",'org.apache.catalina.startup.Bootstrap','start')
$proc=Start-Process -FilePath $java -ArgumentList $args -WorkingDirectory $project -WindowStyle Hidden -RedirectStandardOutput "$base\logs\stdout.log" -RedirectStandardError "$base\logs\stderr.log" -PassThru
$proc.Id|Set-Content "$base\tomcat.pid"
Write-Output "Tomcat PID: $($proc.Id) / URL: http://localhost:$Port/game-growth-system/"
