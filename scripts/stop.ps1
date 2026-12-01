param([string]$TomcatHome=$env:CATALINA_HOME,[string]$JavaHome=$env:JAVA_HOME)
$ErrorActionPreference='Stop'
$base=Join-Path (Split-Path $PSScriptRoot -Parent) 'runtime\tomcat'
$file=Join-Path $base 'tomcat.pid'
if(-not(Test-Path $file)){Write-Output 'No managed Tomcat process found.';exit}
$tomcatProcessId=[int](Get-Content $file)
$process=Get-CimInstance Win32_Process -Filter "ProcessId=$tomcatProcessId" -ErrorAction SilentlyContinue
if(-not $process){Remove-Item -LiteralPath $file;exit}
if(-not $process.CommandLine.Contains("-Dcatalina.base=$base")){throw 'Process identity changed; refusing to stop an unrelated process.'}
if(-not $JavaHome -or -not $TomcatHome){throw 'Set JAVA_HOME and CATALINA_HOME before stopping.'}
$cp="$TomcatHome\bin\bootstrap.jar;$TomcatHome\bin\tomcat-juli.jar"
& "$JavaHome\bin\java.exe" "-Dcatalina.home=$TomcatHome" "-Dcatalina.base=$base" -classpath $cp org.apache.catalina.startup.Bootstrap stop
if($LASTEXITCODE -ne 0){throw 'Graceful stop failed; inspect logs.'}
Wait-Process -Id $tomcatProcessId -Timeout 30 -ErrorAction SilentlyContinue
if(Get-Process -Id $tomcatProcessId -ErrorAction SilentlyContinue){throw 'Tomcat has not exited.'}
Remove-Item -LiteralPath $file
Write-Output 'Project Tomcat gracefully stopped.'
