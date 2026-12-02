# Usage: .\run.ps1 <day> [inputFile]     e.g.  .\run.ps1 3   or   .\run.ps1 3 example
param([Parameter(Mandatory = $true)][int]$Day, [string]$File = "input.txt")
$ErrorActionPreference = "Stop"
Set-Location $PSScriptRoot
$sources = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { '"' + $_.FullName.Replace('\', '/') + '"' }
$argFile = Join-Path $PSScriptRoot "out/sources.txt"
New-Item -ItemType Directory -Force out | Out-Null
[System.IO.File]::WriteAllLines($argFile, [string[]]$sources)
javac -d out/classes "@$argFile"
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
java -cp out/classes aoc.Main $Day $File
