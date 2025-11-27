# EDUSHARE_PROJECT (LastWorkingCopy)

Run the GUI (Swing) or CLI from PowerShell.

Run GUI:

```powershell
cd 'C:\Users\COMPUMARTS\Desktop\Java\EDUSHARE_PROJECT-LastWorkingCopy'
.\run-gui.ps1
```

Run CLI:

```powershell
cd 'C:\Users\COMPUMARTS\Desktop\Java\EDUSHARE_PROJECT-LastWorkingCopy'
.\run-cli.ps1
```

Notes:
- The GUI will try to use FlatLaf (if you add the FlatLaf JAR to the classpath). If FlatLaf is not available, it falls back to Nimbus.
- To use FlatLaf, download `flatlaf-<version>.jar` and run with:
  ```powershell
  java -cp .\bin;path\to\flatlaf-1.6.jar View.GuiLauncher
  ```
- Data files (`users.csv`, `courses.csv`, `enrollments.csv`) are used in the working directory.
# EDUSHARE_PROJECT — Run Instructions

This repository contains a small Java app with both a console interface and a simple Swing GUI.

Quick run (PowerShell) — from project root where `src` is located:

Run the GUI:
```powershell
./run-gui.ps1
```

Run the CLI:
```powershell
./run-cli.ps1
```

Notes:
- The scripts compile Java source files into `bin` and then run the chosen main class.
- Data files (`users.csv`, `courses.csv`, `enrollments.csv`) are read/written relative to the working directory. Run the scripts from the project root so the app uses the repository CSV files.
- If compilation fails, open the editor/IDE and fix reported Java errors before running the script again.

Next steps you might want:
- Standardize data storage into a `data/` folder (I can add this).
- Add a `logout()` method to `UserManager` and improve GUI logout flow.
- Add a `ProfessorPanel` UI for professor features.
# Edushare-ProjectOOP
