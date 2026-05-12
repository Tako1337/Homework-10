# Quick Start — Homework 10

## Requirements

- Java 17 or newer
- Terminal or VS Code
- No Maven or Gradle

## Windows PowerShell

```powershell
New-Item -ItemType Directory -Force out
$files = Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName }
javac -d out $files
java -cp out com.narxoz.rpg.Main
```

## macOS or Linux

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out com.narxoz.rpg.Main
```

## VS Code

Open the `homework-rpg-10` folder, open `Main.java`, then press Run.
