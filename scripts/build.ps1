param([string]$JavaHome=$env:JAVA_HOME)
$ErrorActionPreference='Stop'
if(-not $JavaHome){throw 'Set JAVA_HOME to JDK 8 or 11, or pass -JavaHome.'}
$env:JAVA_HOME=$JavaHome
$env:Path="$JavaHome\bin;$env:Path"
$project=Split-Path $PSScriptRoot -Parent
Push-Location $project
try { & mvn.cmd -B clean package; if($LASTEXITCODE -ne 0){throw 'Maven build failed'} }
finally { Pop-Location }
