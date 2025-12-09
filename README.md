# 简易计算器应用

这是一个基于Android平台开发的简易计算器应用，支持基本的数学运算功能。

## 功能特点

- 支持基本四则运算：加法、减法、乘法、除法
- 支持小数点输入
- 支持正负号切换
- 支持清除操作
- 错误处理（如除以零）

## 项目结构

```
JiSuanji/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── AndroidManifest.xml
│   │       ├── java/com/example/jisuanji/
│   │       │   └── MainActivity.java
│   │       └── res/
│   │           ├── layout/
│   │           │   └── activity_main.xml
│   │           ├── mipmap-*/
│   │           │   └── [图标文件]
│   │           └── values/
│   │               ├── colors.xml
│   │               └── styles.xml
│   └── build.gradle
├── build.gradle
├── gradle.properties
├── settings.gradle
└── README.md
```

## 如何使用

1. 使用Android Studio导入此项目
2. 确保配置了正确的Android SDK
3. 构建并运行应用到模拟器或真实设备上

## 技术实现

- **UI界面**：使用ConstraintLayout和GridLayout构建响应式布局
- **计算逻辑**：在MainActivity中实现基本的算术运算功能
- **错误处理**：包含除以零检测和数字格式验证

## 开发环境

- Android Studio
- Android SDK (API 21+)
- Java
