@echo off
echo 检查Java版本...
java -version
echo.
if %ERRORLEVEL% neq 0 (
    echo 错误：未找到Java！请先安装Java 17或更高版本
    echo 下载地址：https://www.oracle.com/java/technologies/downloads/
    pause
    exit /b 1
) else (
    echo Java环境正常！可以运行贪吃蛇游戏。
    pause
)