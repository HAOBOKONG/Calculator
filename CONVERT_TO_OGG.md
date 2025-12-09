# 将音频转换为 OGG 格式以优化延迟

## 为什么使用 OGG？

OGG Vorbis 格式在 Android 上：
- **解码更快**：比 MP3 解码速度快
- **延迟更低**：更适合短音效
- **文件更小**：相同质量下文件更小
- **原生支持**：Android 原生支持 OGG

## 转换方法

### 方法 1：使用 Audacity（推荐，免费）

1. **下载并安装 Audacity**
   - 访问：https://www.audacityteam.org/
   - 下载并安装

2. **打开音频文件**
   - 打开 Audacity
   - 点击 `File` → `Open`
   - 选择 `man_cut.mp3`

3. **导出为 OGG**
   - 点击 `File` → `Export` → `Export as OGG`
   - 在导出对话框中：
     - **Quality**: 选择 3-5（对于按钮音效足够）
     - **File name**: 输入 `button_sound.ogg`
     - 点击 `Save`

4. **替换文件**
   - 将生成的 `button_sound.ogg` 复制到 `app/src/main/res/raw/` 目录
   - 删除或重命名旧的 `button_sound.mp3`

### 方法 2：使用在线转换工具

1. 访问在线转换网站（如 https://convertio.co/zh/mp3-ogg/）
2. 上传 `man_cut.mp3`
3. 选择输出格式为 OGG
4. 下载转换后的文件
5. 重命名为 `button_sound.ogg` 并放到 `app/src/main/res/raw/` 目录

### 方法 3：使用 FFmpeg（命令行）

如果你安装了 FFmpeg：

```bash
ffmpeg -i man_cut.mp3 -codec:a libvorbis -qscale:a 3 button_sound.ogg
```

然后将 `button_sound.ogg` 复制到 `app/src/main/res/raw/` 目录。

## 推荐的 OGG 设置

对于按钮音效，建议：
- **Quality**: 3-5（平衡文件大小和音质）
- **采样率**: 22050 Hz 或 44100 Hz
- **时长**: 0.1-0.3 秒（越短越好）

## 更新代码

代码已经支持 OGG 格式，只需要：
1. 将文件命名为 `button_sound.ogg`
2. 放在 `app/src/main/res/raw/` 目录
3. 代码会自动识别并使用

