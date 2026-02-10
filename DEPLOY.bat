@echo off
REM ============================================================================
REM EMPLOYEE MANAGEMENT SYSTEM - TOMCAT DEPLOYMENT BATCH SCRIPT
REM ============================================================================
REM This script must be run as ADMINISTRATOR
REM Right-click this file and select "Run as administrator"
REM ============================================================================

cls
echo.
echo ============================================================================
echo          EMPLOYEE MANAGEMENT SYSTEM - DEPLOYMENT
echo ============================================================================
echo.

REM Get Tomcat path
set TOMCAT_PATH=C:\Program Files\apache-tomcat-9.0.107
set WAR_SOURCE=C:\Users\rayud\OneDrive\Desktop\ESM\EmployeeManagement\target\EmployeeManagement.war
set WAR_DEST=%TOMCAT_PATH%\webapps\EmployeeManagement.war

REM Verify WAR file exists
if not exist "%WAR_SOURCE%" (
    echo ERROR: WAR file not found at %WAR_SOURCE%
    echo Please run 'mvn clean package' first
    pause
    exit /b 1
)

REM Verify Tomcat exists
if not exist "%TOMCAT_PATH%" (
    echo ERROR: Tomcat not found at %TOMCAT_PATH%
    pause
    exit /b 1
)

echo Step 1: Stopping Tomcat...
call "%TOMCAT_PATH%\bin\shutdown.bat" 2>nul
timeout /t 3 /nobreak >nul
echo OK - Tomcat stopped
echo.

echo Step 2: Cleaning old deployment...
if exist "%TOMCAT_PATH%\webapps\EmployeeManagement" (
    rmdir /s /q "%TOMCAT_PATH%\webapps\EmployeeManagement" 2>nul
)
if exist "%TOMCAT_PATH%\webapps\EmployeeManagement.war" (
    del "%TOMCAT_PATH%\webapps\EmployeeManagement.war" 2>nul
)
echo OK - Old files removed
echo.

echo Step 3: Copying WAR file...
copy /y "%WAR_SOURCE%" "%WAR_DEST%" >nul
if errorlevel 1 (
    echo ERROR: Failed to copy WAR file
    echo Check that you have permission to write to Tomcat directory
    pause
    exit /b 1
)
echo OK - WAR file copied
echo.

echo Step 4: Starting Tomcat...
call "%TOMCAT_PATH%\bin\startup.bat" 2>nul
echo OK - Tomcat startup command sent
echo.

echo ============================================================================
echo DEPLOYMENT IN PROGRESS
echo ============================================================================
echo.
echo Waiting for Tomcat to start and extract WAR file...
echo This may take 30-60 seconds...
echo.

timeout /t 30 /nobreak

echo.
echo ============================================================================
echo DEPLOYMENT COMPLETE!
echo ============================================================================
echo.
echo Application URL: http://localhost:8080/EmployeeManagement
echo.
echo Login Credentials:
echo   Username: admin
echo   Password: admin123
echo.
echo If you see a blank page, wait 30 more seconds for warmup.
echo.
pause
