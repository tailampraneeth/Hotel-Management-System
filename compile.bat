@echo off
REM ============================================================
REM  Hotel Management System - COMPILE SCRIPT (Windows)
REM  Run this FIRST before running run.bat
REM ============================================================

REM --- Check Java is installed ---
java -version >nul 2>&1
IF ERRORLEVEL 1 (
    echo [ERROR] Java not found. Please install JDK 21 from:
    echo         https://www.oracle.com/java/technologies/downloads/
    pause
    exit /b 1
)

REM --- Set JavaFX path ---
REM  Edit this line to point to your JavaFX SDK lib folder
SET FX_PATH=C:\javafx-sdk\lib

REM --- Check JavaFX exists ---
IF NOT EXIST "%FX_PATH%\javafx.controls.jar" (
    echo [ERROR] JavaFX not found at: %FX_PATH%
    echo.
    echo  1. Download JavaFX 21 SDK from: https://gluonhq.com/products/javafx/
    echo  2. Extract it to C:\javafx-sdk
    echo  3. Or edit FX_PATH in this file to match your install location.
    pause
    exit /b 1
)

REM --- Compile ---
echo [INFO] Compiling sources...
IF NOT EXIST out mkdir out

javac --module-path "%FX_PATH%" ^
      --add-modules javafx.controls,javafx.fxml ^
      -d out ^
      src\hotel\*.java

IF ERRORLEVEL 1 (
    echo [ERROR] Compilation failed. Check errors above.
    pause
    exit /b 1
)

REM --- Build JAR ---
echo [INFO] Building JAR...
jar cfm HotelManagement.jar manifest_win.txt -C out .

echo.
echo [SUCCESS] Build complete! Now run:  run.bat
pause
