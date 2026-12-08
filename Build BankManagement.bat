@echo off
cd /d "%~dp0"
where javac >nul 2>&1
if errorlevel 1 (
    echo JDK 17 or newer is required. Install a JDK and add it to PATH.
    pause
    exit /b 1
)
if not exist build\classes mkdir build\classes
if not exist dist mkdir dist
javac --release 17 -encoding UTF-8 -d build\classes src\bankmanagement\*.java
if errorlevel 1 goto failed
xcopy /E /I /Y src\Icon build\classes\Icon >nul
jar --create --file dist\BankManagement.jar --main-class bankmanagement.BankManagement -C build\classes .
if errorlevel 1 goto failed
echo Build successful. Open Run BankManagement.bat to start the application.
pause
exit /b 0
:failed
echo Build failed. See the compiler output above.
pause
exit /b 1
