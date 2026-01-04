# Java 17 PowerShell 安装脚本
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Java 17 PowerShell 安装助手" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# 检查是否已有Java
try {
    $javaVersion = java -version 2>&1
    Write-Host "检测到已安装Java：" -ForegroundColor Yellow
    Write-Host $javaVersion[0] -ForegroundColor Green
    Write-Host ""
    
    $choice = Read-Host "是否要重新安装Java 17? (y/n)"
    if ($choice -ne "y") {
        Write-Host "安装已取消" -ForegroundColor Red
        exit 0
    }
} catch {
    Write-Host "未检测到Java，将为您安装Java 17" -ForegroundColor Yellow
}

Write-Host ""
Write-Host "选择安装方式：" -ForegroundColor Cyan
Write-Host "1. 下载Oracle JDK 17（推荐）"
Write-Host "2. 下载OpenJDK 17（开源）"
Write-Host "3. 使用winget安装（如果有）"
Write-Host ""

$installType = Read-Host "请选择安装方式 (1-3)"

switch ($installType) {
    "1" {
        Write-Host "正在打开Oracle JDK 17下载页面..." -ForegroundColor Green
        Start-Process "https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html"
        Write-Host "请下载适合Windows x64的版本并运行安装" -ForegroundColor Yellow
    }
    "2" {
        Write-Host "正在打开Adoptium OpenJDK 17下载页面..." -ForegroundColor Green
        Start-Process "https://adoptium.net/temurin/releases/?version=17"
        Write-Host "请下载Windows x64版本并运行安装" -ForegroundColor Yellow
    }
    "3" {
        try {
            Write-Host "正在使用winget安装Java 17..." -ForegroundColor Green
            winget install Oracle.JDK.17
            if ($LASTEXITCODE -eq 0) {
                Write-Host "Java 17安装成功！" -ForegroundColor Green
            } else {
                Write-Host "winget安装失败，请手动下载" -ForegroundColor Red
            }
        } catch {
            Write-Host "winget不可用，请选择其他方式" -ForegroundColor Red
        }
    }
    default {
        Write-Host "无效选择，请重新运行脚本" -ForegroundColor Red
        exit 1
    }
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "安装完成后请重启PowerShell" -ForegroundColor Yellow
Write-Host "然后运行: java -version 验证安装" -ForegroundColor Yellow
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""
Read-Host "按回车键退出"