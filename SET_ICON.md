# 快速设置应用图标

## 最简单的方法（推荐）

### 使用 Android Studio 的图标生成工具：

1. **打开 Android Studio**
2. **右键点击 `app` 文件夹**（在项目视图中）
3. **选择 `New` → `Image Asset`**
4. **在打开的对话框中：**
   - **Icon Type**: 选择 `Launcher Icons (Adaptive and Legacy)`
   - **Foreground Layer**:
     - 点击 `Image` 标签（不是 Clip Art）
     - 点击文件夹图标 📁
     - 选择你的图片文件（支持 PNG、JPG 等格式）
     - 调整图片大小和位置（可以缩放和移动）
   - **Background Layer**:
     - 可以选择纯色背景（如白色、透明等）
     - 或者使用图片作为背景
5. **点击 `Next`**
6. **确认预览效果**
7. **点击 `Finish`**

Android Studio 会自动：
- 生成所有需要的尺寸（mdpi, hdpi, xhdpi, xxhdpi, xxxhdpi）
- 生成自适应图标配置
- 生成圆形图标
- 更新所有必要的文件

## 注意事项

- **图片建议尺寸**: 至少 512x512 像素，最好是正方形
- **图片格式**: PNG（支持透明）或 JPG
- **图片内容**: 建议使用简洁、清晰的图标，避免过于复杂的细节

## 如果遇到问题

如果 Android Studio 的图标生成工具不可用，你可以：
1. 使用在线工具生成图标（如 https://icon.kitchen/）
2. 手动替换 `app/src/main/res/mipmap-*/` 目录中的图标文件

