package com.example.jisuanji;

import androidx.appcompat.app.AppCompatActivity;

import android.media.MediaPlayer;
import android.media.SoundPool;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    // UI组件
    private TextView display;
    private Button buttonBackspace, buttonClear, buttonDivide, buttonMultiply, buttonSubtract, buttonAdd, buttonEquals;
    private Button button0, button1, button2, button3, button4, button5, button6, button7, button8, button9,
            buttonDecimal;

    // 计算器状态变量
    private String currentNumber = "";
    private String previousNumber = "";
    private String operator = "";
    private boolean isNewNumber = true;
    private boolean hasDecimal = false;

    // 音效播放器
    private SoundPool soundPool;
    private int soundId;
    private boolean isSoundLoaded = false;

    // 音乐播放器
    private MediaPlayer mediaPlayer;
    private ImageButton buttonMusicPlayer;
    private boolean isMusicPlaying = false;

    // 音效开关
    private ImageButton buttonSoundToggle;
    private boolean isSoundEnabled = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 初始化UI组件
        initializeUI();

        // 初始化音效
        initializeSound();

        // 初始化音乐播放器
        initializeMusicPlayer();

        // 设置按钮监听器
        setButtonListeners();
    }

    private void initializeUI() {
        display = findViewById(R.id.display);
        buttonBackspace = findViewById(R.id.button_backspace);
        buttonClear = findViewById(R.id.button_clear);
        buttonDivide = findViewById(R.id.button_divide);
        buttonMultiply = findViewById(R.id.button_multiply);
        buttonSubtract = findViewById(R.id.button_subtract);
        buttonAdd = findViewById(R.id.button_add);
        buttonEquals = findViewById(R.id.button_equals);
        button0 = findViewById(R.id.button_0);
        button1 = findViewById(R.id.button_1);
        button2 = findViewById(R.id.button_2);
        button3 = findViewById(R.id.button_3);
        button4 = findViewById(R.id.button_4);
        button5 = findViewById(R.id.button_5);
        button6 = findViewById(R.id.button_6);
        button7 = findViewById(R.id.button_7);
        button8 = findViewById(R.id.button_8);
        button9 = findViewById(R.id.button_9);
        buttonDecimal = findViewById(R.id.button_decimal);
        buttonMusicPlayer = findViewById(R.id.button_music_player);
        buttonSoundToggle = findViewById(R.id.button_sound_toggle);
    }

    private void initializeSound() {
        // 创建 SoundPool，支持最多 20 个并发流，提高响应速度
        soundPool = new SoundPool.Builder()
                .setMaxStreams(20)
                .build();
        
        // 设置加载完成监听器
        soundPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() {
            @Override
            public void onLoadComplete(SoundPool soundPool, int sampleId, int status) {
                if (status == 0) {
                    isSoundLoaded = true;
                    // 预热：静默播放一次，确保音频已解码并准备好
                    soundPool.play(soundId, 0.0f, 0.0f, 0, 0, 1.0f);
                }
            }
        });
        
        // 加载音频文件（OGG格式，延迟更低）
        try {
            // SoundPool 会自动识别 OGG 或 MP3 格式
            // 如果存在 button_sound.ogg，会优先使用它
            soundId = soundPool.load(this, R.raw.button_sound, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void playButtonSound() {
        // 如果音效已关闭，不播放
        if (!isSoundEnabled) {
            return;
        }
        
        try {
            // 确保音频已加载完成后再播放
            if (soundPool != null && soundId != 0 && isSoundLoaded) {
                // 参数说明：
                // soundId: 要播放的声音ID
                // 1.0f: 左声道音量 (0.0-1.0)
                // 1.0f: 右声道音量 (0.0-1.0)
                // 0: 优先级 (0 = 最低优先级，立即播放，不等待)
                // 0: 循环次数 (0 = 不循环)
                // 1.0f: 播放速度 (1.0 = 正常速度)
                // 使用最低优先级(0)确保立即播放，不会被其他音频阻塞
                soundPool.play(soundId, 1.0f, 1.0f, 0, 0, 1.0f);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void initializeMusicPlayer() {
        try {
            mediaPlayer = MediaPlayer.create(this, R.raw.background_music);
            if (mediaPlayer != null) {
                mediaPlayer.setLooping(true); // 循环播放
                mediaPlayer.setVolume(0.5f, 0.5f); // 设置音量
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 设置播放器按钮监听器
        if (buttonMusicPlayer != null) {
            buttonMusicPlayer.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    toggleMusic();
                }
            });
        }

        // 设置音效开关按钮监听器
        if (buttonSoundToggle != null) {
            buttonSoundToggle.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    toggleSound();
                }
            });
        }
    }

    private void toggleSound() {
        isSoundEnabled = !isSoundEnabled;
        // 更新按钮图标
        if (buttonSoundToggle != null) {
            if (isSoundEnabled) {
                buttonSoundToggle.setImageResource(android.R.drawable.ic_lock_silent_mode_off);
            } else {
                buttonSoundToggle.setImageResource(android.R.drawable.ic_lock_silent_mode);
            }
        }
    }

    private void toggleMusic() {
        try {
            if (mediaPlayer != null) {
                if (isMusicPlaying) {
                    // 暂停音乐
                    mediaPlayer.pause();
                    buttonMusicPlayer.setImageResource(android.R.drawable.ic_media_play);
                    isMusicPlaying = false;
                } else {
                    // 播放音乐
                    mediaPlayer.start();
                    buttonMusicPlayer.setImageResource(android.R.drawable.ic_media_pause);
                    isMusicPlaying = true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setButtonListeners() {
        // 数字按钮监听器
        View.OnClickListener numberClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playButtonSound();
                Button button = (Button) v;
                String digit = button.getText().toString();
                handleNumberClick(digit);
            }
        };

        // 运算符按钮监听器
        View.OnClickListener operatorClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playButtonSound();
                Button button = (Button) v;
                String op = button.getText().toString();
                handleOperatorClick(op);
            }
        };

        // 为数字按钮设置监听器
        button0.setOnClickListener(numberClickListener);
        button1.setOnClickListener(numberClickListener);
        button2.setOnClickListener(numberClickListener);
        button3.setOnClickListener(numberClickListener);
        button4.setOnClickListener(numberClickListener);
        button5.setOnClickListener(numberClickListener);
        button6.setOnClickListener(numberClickListener);
        button7.setOnClickListener(numberClickListener);
        button8.setOnClickListener(numberClickListener);
        button9.setOnClickListener(numberClickListener);

        // 为运算符按钮设置监听器
        buttonDivide.setOnClickListener(operatorClickListener);
        buttonMultiply.setOnClickListener(operatorClickListener);
        buttonSubtract.setOnClickListener(operatorClickListener);
        buttonAdd.setOnClickListener(operatorClickListener);

        // 等号按钮监听器
        buttonEquals.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playButtonSound();
                calculateResult();
            }
        });

        // 退格按钮监听器
        buttonBackspace.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playButtonSound();
                handleBackspace();
            }
        });

        // 清除按钮监听器
        buttonClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playButtonSound();
                clearCalculator();
            }
        });

        // 小数点按钮监听器
        buttonDecimal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playButtonSound();
                handleDecimalClick();
            }
        });

    }

    private void handleNumberClick(String digit) {
        if (isNewNumber) {
            currentNumber = digit;
            isNewNumber = false;
        } else {
            // 限制输入数字的长度，防止显示问题
            if (currentNumber.length() < 12) {
                currentNumber += digit;
            }
        }
        updateDisplay();
    }

    private void handleOperatorClick(String op) {
        // 如果当前没有数字，且用户点击的不是负号运算符，则不处理
        if (currentNumber.isEmpty() && !op.equals("−")) {
            return;
        }

        // 如果有等待处理的计算，先计算结果
        if (!previousNumber.isEmpty() && !operator.isEmpty() && !isNewNumber) {
            calculateResult();
        }

        // 存储当前数字和运算符
        previousNumber = currentNumber;
        operator = op;
        isNewNumber = true;
        hasDecimal = false;
        updateDisplay(); // 更新显示，显示运算符
    }

    private void handleDecimalClick() {
        if (isNewNumber) {
            currentNumber = "0.";
            isNewNumber = false;
            hasDecimal = true;
        } else if (!hasDecimal) {
            currentNumber += ".";
            hasDecimal = true;
        }
        updateDisplay();
    }

    private void calculateResult() {
        // 确保有足够的信息进行计算
        if (previousNumber.isEmpty() || operator.isEmpty() || currentNumber.isEmpty()) {
            return;
        }

        try {
            // 转换数字字符串为double进行计算
            double prevValue = Double.parseDouble(previousNumber);
            double currentValue = Double.parseDouble(currentNumber);
            double result = 0;

            // 根据运算符执行相应的计算
            switch (operator) {
                case "+":
                    result = prevValue + currentValue;
                    break;
                case "−":
                    result = prevValue - currentValue;
                    break;
                case "×":
                    result = prevValue * currentValue;
                    break;
                case "÷":
                    // 防止除以零的错误
                    if (currentValue == 0) {
                        display.setText("错误");
                        resetState();
                        return;
                    }
                    result = prevValue / currentValue;
                    break;
            }

            // 格式化结果，去除不必要的小数部分
            if (result == Math.floor(result)) {
                // 整数结果不显示小数点
                currentNumber = String.valueOf((long) result);
            } else {
                // 小数结果，保留适当的精度
                currentNumber = String.valueOf(result);
                // 限制小数位数，防止显示过长
                if (currentNumber.length() > 12) {
                    currentNumber = currentNumber.substring(0, 12);
                }
                hasDecimal = true;
            }

            // 显示结果并重置状态
            previousNumber = "";
            operator = "";
            isNewNumber = true;
            updateDisplay(); // 使用updateDisplay来更新显示

        } catch (NumberFormatException e) {
            // 处理可能的数字格式错误
            display.setText("错误");
            resetState();
        }
    }

    private void clearCalculator() {
        currentNumber = "";
        previousNumber = "";
        operator = "";
        isNewNumber = true;
        hasDecimal = false;
        updateDisplay(); // 使用updateDisplay来更新显示
    }

    private void resetState() {
        currentNumber = "";
        previousNumber = "";
        operator = "";
        isNewNumber = true;
        hasDecimal = false;
    }

    private void updateDisplay() {
        StringBuilder displayText = new StringBuilder();
        
        // 如果有之前的数字和运算符，显示它们
        if (!previousNumber.isEmpty() && !operator.isEmpty()) {
            displayText.append(previousNumber).append(" ").append(operator);
            if (!currentNumber.isEmpty() && !isNewNumber) {
                displayText.append(" ").append(currentNumber);
            }
        } else if (!currentNumber.isEmpty()) {
            displayText.append(currentNumber);
        } else {
            displayText.append("0");
        }
        
        display.setText(displayText.toString());
    }

    private void handleBackspace() {
        if (!currentNumber.isEmpty() && !isNewNumber) {
            // 删除最后一个字符
            currentNumber = currentNumber.substring(0, currentNumber.length() - 1);
            // 如果删除后为空，重置状态
            if (currentNumber.isEmpty()) {
                currentNumber = "";
                isNewNumber = true;
            }
            updateDisplay();
        } else if (!previousNumber.isEmpty() && !operator.isEmpty() && isNewNumber) {
            // 如果正在等待输入新数字，删除运算符
            operator = "";
            currentNumber = previousNumber;
            previousNumber = "";
            isNewNumber = false;
            updateDisplay();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // 释放 SoundPool 资源
        if (soundPool != null) {
            soundPool.release();
            soundPool = null;
        }
        // 释放 MediaPlayer 资源
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
            }
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        // 当应用进入后台时暂停音乐
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
            isMusicPlaying = false;
            if (buttonMusicPlayer != null) {
                buttonMusicPlayer.setImageResource(android.R.drawable.ic_media_play);
            }
        }
    }
}
