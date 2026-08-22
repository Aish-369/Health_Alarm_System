#!/bin/bash
# Shell script to compile and run Health Alarm Java Application

# Set variables
JAVA_SRC_DIR="src"
BUILD_DIR="build"
LIB_DIR="lib"
POSTGRESQL_JAR="postgresql-42.7.1.jar"
MAIN_CLASS="com.healthalarm.app.HealthAlarmApp"

echo "========================================"
echo "Health Alarm System - Compile and Run"
echo "========================================"

# Check if build directory exists, if not create it
if [ ! -d "$BUILD_DIR" ]; then
    echo "Creating build directory..."
    mkdir -p "$BUILD_DIR"
fi

# Check if lib directory and PostgreSQL driver exist
if [ ! -f "$LIB_DIR/$POSTGRESQL_JAR" ]; then
    echo ""
    echo "ERROR: PostgreSQL JDBC driver not found!"
    echo "Please download postgresql-42.7.1.jar and place it in the lib/ folder"
    echo "Download from: https://jdbc.postgresql.org/download/"
    exit 1
fi

# Compile Java files
echo ""
echo "Compiling Java files..."
javac -d "$BUILD_DIR" -cp "$LIB_DIR/$POSTGRESQL_JAR" \
    "$JAVA_SRC_DIR"/com/healthalarm/db/*.java \
    "$JAVA_SRC_DIR"/com/healthalarm/model/*.java \
    "$JAVA_SRC_DIR"/com/healthalarm/dao/*.java \
    "$JAVA_SRC_DIR"/com/healthalarm/ui/*.java \
    "$JAVA_SRC_DIR"/com/healthalarm/app/*.java

if [ $? -ne 0 ]; then
    echo ""
    echo "ERROR: Compilation failed!"
    exit 1
fi

echo "Compilation successful!"
echo ""
echo "Running application..."
echo ""

# Run the application
java -cp "$BUILD_DIR:$LIB_DIR/$POSTGRESQL_JAR" "$MAIN_CLASS"
