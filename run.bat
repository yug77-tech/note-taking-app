@echo off
REM Note-Taking Application Build and Run Script for Windows

echo ==========================================
echo    Note-Taking Application Setup
echo ==========================================
echo.

REM Create output directory
if not exist "..\build\classes" mkdir "..\build\classes"

echo Compiling Java source files...
echo.

REM Compile all Java files
javac -d ..\build\classes ^
    src\main\java\com\noteapp\model\Note.java ^
    src\main\java\com\noteapp\service\NoteService.java ^
    src\main\java\com\noteapp\ui\NoteAppGUI.java

if %ERRORLEVEL% EQU 0 (
    echo Compilation successful!
    echo.
    echo Launching Note-Taking Application...
    echo.
    
    REM Run the application
    cd ..\build\classes
    java com.noteapp.ui.NoteAppGUI
) else (
    echo Compilation failed! Please check for errors.
    pause
    exit /b 1
)
