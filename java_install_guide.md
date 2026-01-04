# Java 17 安装指南

## 方法一：使用自动安装脚本（推荐）

1. 双击运行 `install_java17.bat`
2. 选择安装方式：
   - 选择1：Oracle JDK 17（官方推荐）
   - 选择2：OpenJDK 17（开源版本）
   - 选择3：手动下载

## 方法二：手动下载安装

### Oracle JDK 17（推荐）
1. 访问：https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html
2. 找到 "Java SE Development Kit 17.0.x"
3. 下载 Windows x64 Installer 版本
4. 运行安装程序

### OpenJDK 17（开源版本）
1. 访问：https://adoptium.net/temurin/releases/?version=17
2. 选择 Windows，版本 17，JDK，x64
3. 下载 .msi 安装包
4. 运行安装程序

## 方法三：使用包管理器（如果可用）

### 使用winget（Windows 10/11）
```cmd
winget install Oracle.JDK.17
```

### 使用Chocolatey
```cmd
choco install openjdk17
```

## 安装后验证

安装完成后：
1. 重启命令提示符
2. 运行 `check_java.bat`
3. 或手动运行：`java -version`

应该看到类似输出：
```
java version "17.0.x"
Java(TM) SE Runtime Environment (build 17.0.x)
Java HotSpot(TM) 64-Bit Server VM (build 17.0.x)
```

## 环境变量设置（自动安装通常已配置）

如果需要手动配置：
1. 添加 `JAVA_HOME` 环境变量指向JDK安装目录
2. 在 `PATH` 变量中添加 `%JAVA_HOME%\bin`

## 运行贪吃蛇游戏

安装Java 17后：
1. 运行 `run.bat` 启动游戏
2. 或手动执行：
   ```cmd
   javac *.java
   java MySnake
   ```

## 常见问题

**Q: 安装后仍然提示找不到Java？**
A: 重启命令提示符，检查环境变量是否正确配置

**Q: 需要卸载旧版本Java吗？**
A: 不需要，Java 17可以与其他版本共存

**Q: Oracle JDK和OpenJDK有什么区别？**
A: 功能基本相同，Oracle JDK有商业支持，OpenJDK完全开源