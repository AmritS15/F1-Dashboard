@echo off
REM F1 Championship Dashboard - Launcher for Windows

cd /d "%~dp0"

if exist "target\F1-Dashboard.jar" (
    java -jar target\F1-Dashboard.jar
) else if exist "F1-Dashboard.jar" (
    java -jar F1-Dashboard.jar
) else (
    echo Building application...
    call mvn -q package -DskipTests
    if exist "target\F1-Dashboard.jar" (
        java -jar target\F1-Dashboard.jar
    ) else (
        echo Build failed. Ensure Java and Maven are installed.
    )
)
pause
