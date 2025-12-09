# 应用图标设置指南

## 方法一：使用 Android Studio 的图标生成工具（推荐）

1. 在 Android Studio 中，右键点击 `app` 模块
2. 选择 `New` → `Image Asset`
3. 在 `Icon Type` 中选择 `Launcher Icons (Adaptive and Legacy)`
4. 在 `Foreground Layer` 中：
   - 点击 `Image` 标签
   - 点击文件夹图标，选择你的图片文件
   - 调整图片大小和位置
5. 在 `Background Layer` 中：
   - 可以选择纯色背景或图片背景
6. 点击 `Next`，然后点击 `Finish`

## 方法二：手动替换图标文件

如果你已经准备好了不同尺寸的图标文件，可以按照以下步骤操作：

### 需要的图标尺寸：
- **mipmap-mdpi**: 48x48 px
- **mipmap-hdpi**: 72x72 px
- **mipmap-xhdpi**: 96x96 px
- **mipmap-xxhdpi**: 144x144 px
- **mipmap-xxxhdpi**: 192x192 px

### 自适应图标（Android 8.0+）：
- **Foreground**: 108x108 dp（实际尺寸取决于密度）
- **Background**: 108x108 dp

### 步骤：
1. 将你的图片文件命名为 `ic_launcher.png` 和 `ic_launcher_round.png`
2. 使用图片编辑工具（如 Photoshop、GIMP 或在线工具）生成不同尺寸的图标
3. 将生成的图标文件替换到对应的 `mipmap-*` 目录中

## 方法三：使用提供的脚本（如果可用）

如果你将图片文件放在项目根目录并命名为 `app_icon.png`，可以运行提供的脚本来生成图标。

