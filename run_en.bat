@echo off
echo Compiling Java files...
javac -encoding UTF-8 MySnake_en.java MyPanel_en.java Direction.java
if %ERRORLEVEL% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)
echo Compilation successful! Starting game...
java MySnake_en
pause