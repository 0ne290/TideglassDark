$ErrorActionPreference = "Stop"

if (-not $env:JAVA_HOME) {
    throw "JAVA_HOME is not set. Rider 2026.2 plugin development requires JDK 25."
}

$gradleVersion = "9.0.0"
$tools = Join-Path $PSScriptRoot ".tools"
$gradleHome = Join-Path $tools "gradle-$gradleVersion"
$zip = Join-Path $tools "gradle-$gradleVersion-bin.zip"

New-Item -ItemType Directory -Force -Path $tools | Out-Null

if (-not (Test-Path $gradleHome)) {
    if (-not (Test-Path $zip)) {
        Invoke-WebRequest "https://services.gradle.org/distributions/gradle-$gradleVersion-bin.zip" -OutFile $zip
    }
    Expand-Archive -Force $zip $tools
}

& (Join-Path $gradleHome "bin\gradle.bat") buildPlugin
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }

Write-Host ""
Write-Host "Built plugin archives:"
Get-ChildItem (Join-Path $PSScriptRoot "build\distributions") -Filter *.zip
