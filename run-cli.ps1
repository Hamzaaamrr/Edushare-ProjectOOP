#!/usr/bin/env pwsh
Set-Location -Path (Split-Path -Path $MyInvocation.MyCommand.Definition -Parent)
Write-Host "Compiling project sources..."
javac -d .\bin src\*.java src\**\*.java
if ($LASTEXITCODE -ne 0) { Write-Error "Compilation failed."; exit $LASTEXITCODE }

Write-Host "Starting CLI..."
java -cp .\bin Main
#!/usr/bin/env pwsh
# run-cli.ps1 — compile sources and run the console app (Main)
Set-Location -Path (Split-Path -Path $MyInvocation.MyCommand.Definition -Parent)

Write-Host "Compiling Java sources..."
javac -d .\bin src\*.java src\**\*.java
if ($LASTEXITCODE -ne 0) {
    Write-Error "Compilation failed. Fix errors and try again."
    exit $LASTEXITCODE
}

Write-Host "Launching CLI..."
java -cp .\bin Main
