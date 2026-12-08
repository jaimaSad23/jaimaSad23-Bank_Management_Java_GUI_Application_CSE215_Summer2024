@echo off
cd /d "%~dp0"
where javaw >nul 2>&1
if errorlevel 1 (
    echo Java 17 or newer is required. Install a JDK and add it to PATH.
    pause
    exit /b 1
)
start "NS Bank" javaw -jar "%~dp0dist\BankManagement.jar"
