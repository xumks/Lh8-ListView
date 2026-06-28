# lh8

一个基于 Android 原生 Java 的简单信息录入示例应用。应用支持输入用户名和爱好，提交后在列表中展示记录，并可点击记录弹出确认框进行删除。

## 功能特性

- 用户名和爱好输入表单
- 表单非空校验与 Toast 提示
- 提交后实时添加记录到列表
- 点击列表记录后确认删除
- 基于 Android 原生控件实现，结构简单，适合学习和演示

## 截图

![应用主界面](ScreenShot_2026-06-28_115426_230.png)

## 技术栈

- 语言：Java
- 构建工具：Gradle 8.7
- Android Gradle Plugin：8.6.0
- Compile SDK：34
- Min SDK：28
- 主要依赖：AndroidX AppCompat、Material Components、Activity、ConstraintLayout

## 项目结构

```text
lh8/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/example/lh8/MainActivity.java
│       └── res/layout/activity_main.xml
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## 运行方式

### Android Studio

1. 使用 Android Studio 打开项目根目录。
2. 等待 Gradle 同步完成。
3. 选择模拟器或真机设备。
4. 点击 Run 运行 `app` 模块。

### 命令行构建

在 Windows PowerShell 中执行：

```powershell
.\gradlew.bat assembleDebug
```

构建产物默认位于：

```text
app/build/outputs/apk/debug/app-debug.apk
```

## 核心实现

- `MainActivity.java`：初始化输入框、按钮和列表，处理提交、校验、列表刷新和删除确认逻辑。
- `activity_main.xml`：定义纵向布局，包含用户名输入框、爱好输入框、提交按钮和记录列表。
- `AndroidManifest.xml`：声明应用入口 Activity 和基础应用配置。

## 说明

该项目主要用于 Android 基础控件、事件监听、列表展示和对话框交互的学习演示。
