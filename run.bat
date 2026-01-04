@echo off
echo 正在编译Java文件...
javac -encoding UTF-8 *.java
if %ERRORLEVEL% neq 0 (
    echo 编译失败！
    pause
    exit /b 1
)
echo 编译成功！正在启动游戏...
java MySnake
pause