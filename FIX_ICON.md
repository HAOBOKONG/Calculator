# 修复图标显示问题

## 问题诊断

如果图标没有正确显示，可能的原因：

1. **构建缓存问题** - 需要清理并重新构建
2. **图片尺寸问题** - 自适应图标需要合适的尺寸
3. **传统图标缺失** - Android 8.0 以下设备需要传统图标文件

## 快速修复步骤

### 方法 1：清理并重新构建（推荐先尝试）

1. 在 Android Studio 中：
   - 点击 `Build` → `Clean Project`
   - 等待清理完成
   - 点击 `Build` → `Rebuild Project`

2. 如果还是不行，删除构建缓存：
   - 关闭 Android Studio
   - 删除项目中的 `app/build` 文件夹
   - 删除项目中的 `build` 文件夹
   - 重新打开 Android Studio 并同步项目

### 方法 2：使用 Android Studio 图标生成工具（最可靠）

这是最可靠的方法，会自动生成所有需要的图标：

1. 在 Android Studio 中，右键点击 `app` 文件夹
2. 选择 `New` → `Image Asset`
3. 在 `Icon Type` 中选择 `Launcher Icons (Adaptive and Legacy)`
4. 在 `Foreground Layer` 中：
   - 点击 `Image` 标签
   - 点击文件夹图标，选择 `Yuanshen.png`（项目根目录）
   - 调整图片大小和位置
5. 在 `Background Layer` 中：
   - 选择 `Color` 标签
   - 选择深蓝色（如 #1E3A5F）或你喜欢的颜色
6. 点击 `Next`，然后点击 `Finish`

这会自动：
- 生成所有尺寸的传统图标
- 生成自适应图标配置
- 更新所有必要的文件

### 方法 3：手动检查配置

确保以下文件存在且配置正确：

1. `app/src/main/res/drawable/app_icon.png` - 应该存在
2. `app/src/main/res/drawable/ic_launcher_foreground_new.xml` - 应该引用 app_icon
3. `app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml` - 应该使用 ic_launcher_foreground_new
4. `app/src/main/res/mipmap-anydpi-v26/ic_launcher_round.xml` - 应该使用 ic_launcher_foreground_new

## 如果仍然无法显示

可能需要同时更新传统图标文件（用于 Android 8.0 以下设备）。你可以：
1. 使用在线工具（如 https://icon.kitchen/）生成所有尺寸的图标
2. 将生成的图标文件替换到 `app/src/main/res/mipmap-*/` 目录中

