@echo off
echo ========================================
echo   Participant Management System
echo   (No Maven Required)
echo ========================================
echo.

echo [1/4] Compiling Java classes...
call compile-java.bat
if %ERRORLEVEL% neq 0 (
    echo ERROR: Java compilation failed
    pause
    exit /b 1
)

echo.
echo [2/4] Installing Node.js dependencies...
call npm install
if %ERRORLEVEL% neq 0 (
    echo ERROR: Failed to install Node.js dependencies
    pause
    exit /b 1
)

echo.
echo [3/4] Testing Java backend...
call java-test.bat
if %ERRORLEVEL% neq 0 (
    echo WARNING: Java backend test failed
    echo Please ensure PostgreSQL is running and database 'java_project' exists
    echo.
)

echo.
echo [4/4] Starting web server...
echo.
echo ========================================
echo   System Ready!
echo ========================================
echo   Web Interface: http://localhost:3000
echo   Database: java_project (postgres/root)
echo ========================================
echo.
echo Starting Node.js server...
call npm start
