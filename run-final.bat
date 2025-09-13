@echo off
echo ========================================
echo   Participant Management System
echo ========================================
echo.

echo [1/4] Compiling Java classes...
call mvn clean compile
if %ERRORLEVEL% neq 0 (
    echo ERROR: Failed to compile Java classes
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
echo Testing database connection and Java classes...
call mvn exec:java -Dexec.mainClass="com.oracle.participant.service.Administrator" -q
if %ERRORLEVEL% neq 0 (
    echo WARNING: Java backend test completed with warnings
    echo Please ensure PostgreSQL is running and database is configured
    echo.
)

echo.
echo [4/4] Starting web server...
echo.
echo ========================================
echo   System Ready!
echo ========================================
echo   Web Interface: http://localhost:3000
echo   API Endpoints: http://localhost:3000/api/*
echo ========================================
echo.
echo Starting Node.js server...
call npm start
