#Requires -Version 7.0
<#
    Validation gate. OWL 2 DL profile, HermiT, gUFO SHACL,
    competency questions, and clause coverage.
    Exit code 0 = gate passed, 1 = gate failed.
#>
Set-StrictMode -Version Latest
$ErrorActionPreference = 'Stop'

$root = Split-Path -Parent $PSScriptRoot
Push-Location $root
try {
    Write-Host "=== Running gUFO specification validation gate ===" -ForegroundColor Cyan
    & .\mvnw.cmd test
    $exitCode = $LASTEXITCODE
    if ($exitCode -eq 0) {
        Write-Host "=== GATE PASSED ===" -ForegroundColor Green
    } else {
        Write-Host "=== GATE FAILED ===" -ForegroundColor Red
    }
} catch {
    Write-Host "=== GATE ERROR: $_ ===" -ForegroundColor Red
    $exitCode = 1
} finally {
    Pop-Location
}
exit $exitCode
