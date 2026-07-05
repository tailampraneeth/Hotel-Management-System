@echo off
REM ============================================================
REM  Hotel Management System - RUN SCRIPT (Windows)
REM  Make sure you ran compile.bat first!
REM ============================================================

REM --- Set JavaFX path (must match what you set in compile.bat) ---
SET FX_PATH=C:\javafx-sdk\lib

REM --- Check JAR exists ---
IF NOT EXIST HotelManagement.jar (
    echo [ERROR] HotelManagement.jar not found.
    echo         Please run compile.bat first.
    pause
    exit /b 1
)

REM --- Run the application ---
echo [INFO] Launching Hotel Management System...
java --module-path "%FX_PATH%" ^
     --add-modules javafx.controls,javafx.fxml ^
     --add-opens=java.base/java.lang=ALL-UNNAMED ^
     -cp HotelManagement.jar ^
     hotel.HotelApp

IF ERRORLEVEL 1 (
    echo.
    echo [ERROR] Application failed to start.
    echo  - Make sure FX_PATH in this file points to your JavaFX lib folder.
    echo  - Make sure you ran compile.bat first.
    pause
)
