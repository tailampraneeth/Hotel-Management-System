@echo off
REM ============================================================
REM  Hotel Management System - COMPILE + RUN (Windows)
REM  Edit FX_PATH below before running!
REM ============================================================

SET FX_PATH=C:\javafx-sdk\lib

echo [STEP 1] Checking Java...
java -version >nul 2>&1
IF ERRORLEVEL 1 (
    echo [ERROR] Java not found. Download JDK 21: https://www.oracle.com/java/technologies/downloads/
    pause & exit /b 1
)

echo [STEP 2] Checking JavaFX at %FX_PATH%...
IF NOT EXIST "%FX_PATH%\javafx.controls.jar" (
    echo [ERROR] JavaFX SDK not found at: %FX_PATH%
    echo         Download from: https://gluonhq.com/products/javafx/
    echo         Extract to C:\javafx-sdk  (or update FX_PATH in this file)
    pause & exit /b 1
)

echo [STEP 3] Compiling...
IF NOT EXIST out mkdir out
javac --module-path "%FX_PATH%" --add-modules javafx.controls,javafx.fxml -d out src\hotel\*.java
IF ERRORLEVEL 1 ( echo [ERROR] Compile failed. & pause & exit /b 1 )

echo [STEP 4] Packaging JAR...
jar cfm HotelManagement.jar manifest_win.txt -C out .

echo [STEP 5] Launching...
java --module-path "%FX_PATH%" ^
     --add-modules javafx.controls,javafx.fxml ^
     --add-opens=java.base/java.lang=ALL-UNNAMED ^
     -cp HotelManagement.jar ^
     hotel.HotelApp

pause
