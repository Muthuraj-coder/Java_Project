@echo off
echo ========================================
echo   PostgreSQL Database Setup
echo ========================================
echo.

echo This script will set up the PostgreSQL database for the Participant Management System.
echo.
echo Prerequisites:
echo - PostgreSQL must be installed and running
echo - Default credentials: username=postgres, password=password
echo - If your credentials are different, update ParticipantDAO.java
echo.

set /p continue="Continue with database setup? (y/n): "
if /i not "%continue%"=="y" (
    echo Setup cancelled.
    pause
    exit /b 0
)

echo.
echo [1/3] Creating database...
psql -U postgres -c "CREATE DATABASE participant_db;" 2>nul
if %ERRORLEVEL% equ 0 (
    echo Database 'participant_db' created successfully.
) else (
    echo Database 'participant_db' already exists or creation failed.
)

echo.
echo [2/3] Running database schema...
psql -U postgres -d participant_db -f database_schema.sql
if %ERRORLEVEL% neq 0 (
    echo ERROR: Failed to execute database schema
    echo Please check your PostgreSQL installation and credentials
    pause
    exit /b 1
)

echo.
echo [3/3] Testing database connection...
echo Testing connection from Java application...
call mvn exec:java -Dexec.mainClass="com.oracle.participant.dao.ParticipantDAO" -Dexec.args="test" -q

echo.
echo ========================================
echo   Database Setup Complete!
echo ========================================
echo.
echo You can now run the application using: run-final.bat
echo.
pause
