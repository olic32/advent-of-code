# Usage: .\test.ps1 [day]     e.g.  .\test.ps1   or   .\test.ps1 2
param([int]$Day = 0)
$ErrorActionPreference = "Stop"
Set-Location $PSScriptRoot
$junit = "lib/junit-platform-console-standalone-6.1.3.jar"
New-Item -ItemType Directory -Force out | Out-Null
function Write-Sources($dir, $file) {
    $list = Get-ChildItem -Path $dir -Recurse -Filter *.java | ForEach-Object { '"' + $_.FullName.Replace('\', '/') + '"' }
    [System.IO.File]::WriteAllLines((Join-Path $PSScriptRoot $file), [string[]]$list)
}
Write-Sources src "out/sources.txt"
javac -d out/classes "@out/sources.txt"
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
Write-Sources test "out/test-sources.txt"
javac -d out/test-classes -cp "out/classes;$junit" "@out/test-sources.txt"
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
if ($Day -gt 0) { $select = @("--select-package", ("aoc.day{0:D2}" -f $Day)) } else { $select = @("--scan-classpath") }
java -jar $junit execute -cp "out/classes;out/test-classes" @select --details=tree
exit $LASTEXITCODE
