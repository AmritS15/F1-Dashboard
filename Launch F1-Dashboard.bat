@echo off
cd /d "%~dp0"
if exist "target\F1-Dashboard.jar" (
    start "" java -jar target\F1-Dashboard.jar
) else if exist "F1-Dashboard.jar" (
    start "" java -jar F1-Dashboard.jar
) else (
    echo Run 'mvn package' first to build.
    pause
)
