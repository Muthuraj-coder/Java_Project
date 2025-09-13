@echo off
echo ========================================
echo   Testing Java Backend
echo ========================================
echo.

echo Testing database connection and participant system...
java -cp "target\classes;lib\postgresql-42.6.0.jar" com.oracle.participant.service.Administrator

if %ERRORLEVEL% neq 0 (
    echo.
    echo ERROR: Java test failed
    echo Please check:
    echo 1. Database 'java_project' exists
    echo 2. PostgreSQL is running
    echo 3. Credentials are correct (postgres/root)
    pause
    exit /b 1
)

echo.
echo ========================================
echo   Java Backend Test Complete!
echo ========================================
pause
