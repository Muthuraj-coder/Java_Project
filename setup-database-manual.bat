@echo off
echo ========================================
echo   Manual Database Setup Guide
echo ========================================
echo.

echo The database connection failed because 'java_project' database doesn't exist.
echo Here's how to set it up:
echo.

echo METHOD 1: Using pgAdmin (Recommended)
echo =====================================
echo 1. Open pgAdmin
echo 2. Connect to your PostgreSQL server
echo 3. Right-click on "Databases" and select "Create" ^> "Database..."
echo 4. Name: java_project
echo 5. Click "Save"
echo 6. Right-click on "java_project" database and select "Query Tool"
echo 7. Copy and paste the contents of "create-database.sql" (excluding the CREATE DATABASE line)
echo 8. Execute the SQL
echo.

echo METHOD 2: Using Command Line (if psql is in PATH)
echo ================================================
echo 1. Open Command Prompt as Administrator
echo 2. Run: psql -U postgres
echo 3. Enter your password when prompted
echo 4. Run: CREATE DATABASE java_project;
echo 5. Run: \c java_project
echo 6. Copy and paste the table creation SQL from create-database.sql
echo.

echo METHOD 3: Alternative Connection Test
echo ====================================
echo If you're still having issues, check these:
echo - PostgreSQL service is running
echo - Username: postgres
echo - Password: root
echo - Port: 5432
echo - Host: localhost
echo.

echo Current database configuration in ParticipantDAO.java:
echo =====================================================
findstr /n "DB_URL\|DB_USER\|DB_PASSWORD" src\main\java\com\oracle\participant\dao\ParticipantDAO.java
echo.

echo After setting up the database, test the connection:
echo ==================================================
echo 1. Run: .\java-test.bat
echo 2. Or refresh the web page and click "Test DB Connection"
echo.

pause
