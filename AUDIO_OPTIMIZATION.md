# 音效延迟优化建议

## 当前问题

音频文件 `button_sound.mp3` 大小为 45KB，对于按钮音效来说可能偏大，可能导致延迟。

## 优化方案

### 方案 1：使用更短的音频文件（推荐）

按钮音效应该是很短的音频（0.1-0.5 秒）。建议：

1. **截取音频前 0.3-0.5 秒**
   - 使用音频编辑软件（如 Audacity）打开 `man.MP3`
   - 选择前 0.3-0.5 秒
   - 导出为新的 MP3 文件
   - 替换 `app/src/main/res/raw/button_sound.mp3`

2. **使用 OGG 格式（更推荐）**
   - OGG 格式在 Android 上解码更快
   - 使用 Audacity 导出为 OGG 格式
   - 文件会更小，延迟更低

### 方案 2：使用系统音效

如果延迟仍然存在，可以考虑使用 Android 系统内置的音效：

```java
import android.media.ToneGenerator;

private ToneGenerator toneGenerator;

private void initializeSound() {
    toneGenerator = new ToneGenerator(
        AudioManager.STREAM_MUSIC, 
        ToneGenerator.MAX_VOLUME
    );
}

private void playButtonSound() {
    // 播放一个短促的提示音（100ms）
    toneGenerator.startTone(ToneGenerator.TONE_PROP_BEEP, 100);
}
```

### 方案 3：预加载并预热

当前代码已经实现了预加载，但可以进一步优化：

1. 在应用启动时预加载音频
2. 在第一次播放前先静默播放一次（预热）

## 推荐的音频规格

- **时长**: 0.1-0.5 秒
- **格式**: OGG Vorbis 或 MP3
- **采样率**: 22050 Hz 或 44100 Hz
- **比特率**: 64-128 kbps
- **文件大小**: 5-15 KB

## 快速修复步骤

1. 使用 Audacity 打开 `man.MP3`
2. 选择前 0.3 秒
3. 导出为 OGG 格式，命名为 `button_sound.ogg`
4. 替换 `app/src/main/res/raw/button_sound.mp3`
5. 更新代码中的资源引用（如果需要）

