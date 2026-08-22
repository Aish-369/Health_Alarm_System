@echo off
REM Batch script to compile and run Health Alarm Java Application

setlocal enabledelayedexpansion

REM Set variables
set JAVA_SRC_DIR=src
set BUILD_DIR=build
set LIB_DIR=lib
set POSTGRESQL_JAR=postgresql-42.7.1.jar
set MAIN_CLASS=com.healthalarm.app.HealthAlarmApp

echo ========================================
echo Health Alarm System - Compile and Run
echo ========================================

REM Check if build directory exists, if not create it
if not exist %BUILD_DIR% (
    echo Creating build directory...
    mkdir %BUILD_DIR%
)

REM Check if lib directory and PostgreSQL driver exist
if not exist %LIB_DIR%\%POSTGRESQL_JAR% (
    echo.
    echo ERROR: PostgreSQL JDBC driver not found!
    echo Please download postgresql-42.7.1.jar and place it in the lib/ folder
    echo Download from: https://jdbc.postgresql.org/download/
    pause
    exit /b 1
)

REM Compile Java files
echo.
echo Compiling Java files...
javac -d %BUILD_DIR% -cp "%LIB_DIR%\%POSTGRESQL_JAR%" ^
    %JAVA_SRC_DIR%\com\healthalarm\db\*.java ^
    %JAVA_SRC_DIR%\com\healthalarm\model\*.java ^
    %JAVA_SRC_DIR%\com\healthalarm\dao\*.java ^
    %JAVA_SRC_DIR%\com\healthalarm\ui\*.java ^
    %JAVA_SRC_DIR%\com\healthalarm\app\*.java

if errorlevel 1 (
    echo.
    echo ERROR: Compilation failed!
    pause
    exit /b 1
)

echo Compilation successful!
echo.
echo Running application...
echo.

REM Run the application
java -cp "%BUILD_DIR%;%LIB_DIR%\%POSTGRESQL_JAR%" %MAIN_CLASS%

pause
