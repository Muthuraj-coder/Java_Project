@echo off
echo ========================================
echo   Compiling Java Classes
echo ========================================
echo.

echo [1/3] Creating target directories...
if not exist "target\classes" mkdir target\classes

echo [2/3] Downloading PostgreSQL JDBC driver...
if not exist "lib" mkdir lib
if not exist "lib\postgresql-42.6.0.jar" (
    echo Downloading PostgreSQL JDBC driver...
    powershell -Command "Invoke-WebRequest -Uri 'https://jdbc.postgresql.org/download/postgresql-42.6.0.jar' -OutFile 'lib\postgresql-42.6.0.jar'"
    if %ERRORLEVEL% neq 0 (
        echo ERROR: Failed to download PostgreSQL driver
        echo Please download manually from: https://jdbc.postgresql.org/download/postgresql-42.6.0.jar
        echo Save it to: lib\postgresql-42.6.0.jar
        pause
        exit /b 1
    )
)

echo [3/3] Compiling Java classes...
javac -cp "lib\postgresql-42.6.0.jar" -d target\classes src\main\java\com\oracle\participant\bean\*.java src\main\java\com\oracle\participant\util\*.java src\main\java\com\oracle\participant\dao\*.java src\main\java\com\oracle\participant\service\*.java

if %ERRORLEVEL% neq 0 (
    echo ERROR: Java compilation failed
    echo Make sure Java JDK is installed and in PATH
    pause
    exit /b 1
)

echo.
echo ========================================
echo   Compilation Successful!
echo ========================================
echo.
echo You can now:
echo 1. Test Java backend: java-test.bat
echo 2. Start web server: npm start
echo.
pause
