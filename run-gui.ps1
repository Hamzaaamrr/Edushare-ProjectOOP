#!/usr/bin/env pwsh
Set-Location -Path (Split-Path -Path $MyInvocation.MyCommand.Definition -Parent)
Write-Host "Compiling GUI and project sources..."
javac -d .\bin src\View\*.java src\Service\*.java src\Model\*.java
if ($LASTEXITCODE -ne 0) { Write-Error "Compilation failed."; exit $LASTEXITCODE }

Write-Host "Starting GUI..."
java -cp .\bin View.GuiLauncher
#!/usr/bin/env pwsh
# run-gui.ps1 — compile sources and run the Swing GUI from project root
Set-Location -Path (Split-Path -Path $MyInvocation.MyCommand.Definition -Parent)

Write-Host "Compiling Java sources..."
javac -d .\bin src\View\*.java src\Service\*.java src\Model\*.java
if ($LASTEXITCODE -ne 0) {
    Write-Error "Compilation failed. Fix errors and try again."
    exit $LASTEXITCODE
}

Write-Host "Launching GUI..."
java -cp .\bin View.GuiLauncher
