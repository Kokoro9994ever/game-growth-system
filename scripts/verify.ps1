param([string]$BaseUrl='http://localhost:18088/game-growth-system')
$ErrorActionPreference='Stop'
$health=Invoke-RestMethod "$BaseUrl/health"
if($health.status -ne 'UP'){throw 'Health check failed'}
$hello=Invoke-WebRequest "$BaseUrl/hello?name=JavaEE8" -UseBasicParsing
if($hello.StatusCode -ne 200 -or $hello.Content -notmatch 'JavaEE8'){throw 'Hello check failed'}
Write-Output 'PASS: database health and servlet endpoint'
& "$PSScriptRoot\smoke-test.ps1" -BaseUrl $BaseUrl
