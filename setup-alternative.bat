@echo off
echo ========================================
echo   Alternative Database Setup
echo ========================================
echo.

echo This method will help you set up the database manually.
echo.
echo STEP 1: Configure Database Credentials
echo ----------------------------------------
echo Open this file in your IDE: src\main\java\com\oracle\participant\dao\ParticipantDAO.java
echo.
echo Update lines 11-13 with your PostgreSQL credentials:
echo   DB_URL: jdbc:postgresql://localhost:5432/participant_db
echo   DB_USER: your_postgres_username (usually 'postgres')
echo   DB_PASSWORD: your_postgres_password
echo.

echo STEP 2: Create Database Manually
echo ---------------------------------
echo 1. Open pgAdmin or connect to PostgreSQL
echo 2. Create a new database named: participant_db
echo 3. Run the SQL commands from: database_schema.sql
echo.

echo STEP 3: Test Connection
echo -----------------------
echo After updating credentials, run: mvn compile exec:java -Dexec.mainClass="com.oracle.participant.service.Administrator"
echo.

echo Current database configuration:
echo ===============================
findstr /n "DB_URL\|DB_USER\|DB_PASSWORD" src\main\java\com\oracle\participant\dao\ParticipantDAO.java
echo.

echo Would you like to:
echo [1] Edit ParticipantDAO.java now
echo [2] View database schema SQL
echo [3] Test current connection
echo [4] Exit
echo.

set /p choice="Enter your choice (1-4): "

if "%choice%"=="1" (
    echo Opening ParticipantDAO.java...
    start notepad src\main\java\com\oracle\participant\dao\ParticipantDAO.java
)

if "%choice%"=="2" (
    echo.
    echo ========== Database Schema SQL ==========
    type database_schema.sql
    echo.
    echo ========================================
)

if "%choice%"=="3" (
    echo Testing database connection...
    mvn compile exec:java -Dexec.mainClass="com.oracle.participant.service.Administrator" -q
)

echo.
echo Setup complete! Run 'mvn compile' then 'npm start' to launch the application.
pause
