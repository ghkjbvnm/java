@echo off
echo ========================================
echo Java 17 安装助手
echo ========================================
echo.
echo 正在检查Java版本...
java -version >nul 2>&1
if %ERRORLEVEL% EQU 0 (
    echo 检测到已安装Java，版本信息：
    java -version
    echo.
    set /p choice="是否要重新安装Java 17? (y/n): "
    if /i "%choice%" neq "y" (
        echo 安装已取消
        pause
        exit /b 0
    )
) else (
    echo 未检测到Java，将为您安装Java 17
)

echo.
echo 选择安装方式：
echo 1. 下载Oracle JDK 17（推荐）
echo 2. 下载OpenJDK 17（开源）
echo 3. 打开Java官网手动下载
echo.
set /p install_type="请选择安装方式 (1-3): "

if "%install_type%"=="1" goto oracle_jdk
if "%install_type%"=="2" goto openjdk
if "%install_type%"=="3" goto manual_download
echo 无效选择，请重新运行脚本
pause
exit /b 1

:oracle_jdk
echo.
echo 正在打开Oracle JDK 17下载页面...
echo 请下载适合Windows x64的版本
echo.
start https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html
echo 下载完成后，请运行安装程序并按照提示完成安装
goto finish

:openjdk
echo.
echo 正在打开Adoptium OpenJDK 17下载页面...
echo 请下载Windows x64版本
start https://adoptium.net/temurin/releases/?version=17
echo 下载完成后，请运行安装程序并按照提示完成安装
goto finish

:manual_download
echo.
echo 正在打开Java官方下载页面...
start https://www.java.com/download/
goto finish

:finish
echo.
echo ========================================
echo 安装后请重启命令提示符
echo 然后运行 check_java.bat 验证安装
echo ========================================
echo.
pause