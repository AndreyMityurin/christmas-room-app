package com.example.christmasroom;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    
    private ImageView sceneImage;
    private TextView sceneDescription;
    private Button btnForward, btnBackward;
    
    // Массив с ID изображений для каждой сцены
    private int[] sceneImages = {
        R.drawable.scene1_tree,      // 0 - Елка в комнате
        R.drawable.scene2_fireplace, // 1 - Камин с огнем
        R.drawable.scene3_window,    // 2 - Окно с Дедом Морозом
        R.drawable.scene4_gifts,     // 3 - Подарки под елкой
        R.drawable.scene5_door       // 4 - Дверь с Дедом Морозом
    };
    
    // Описания сцен
    private String[] sceneDescriptions = {
        "Новогодняя елка в уютной комнате",
        "Теплый камин с горящим огнем",
        "За окном Дед Мороз летит на санях!",
        "Подарки под елкой ждут своих хозяев",
        "Дед Мороз входит в комнату!"
    };
    
    private int currentScene = 0;
    private final int totalScenes = 5;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        sceneImage = findViewById(R.id.sceneImage);
        sceneDescription = findViewById(R.id.sceneDescription);
        btnForward = findViewById(R.id.btnForward);
        btnBackward = findViewById(R.id.btnBackward);
        
        // Устанавливаем начальную сцену
        updateScene();
        
        // Обработчик кнопки "Вперед"
        btnForward.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (currentScene < totalScenes - 1) {
                    currentScene++;
                    updateScene();
                }
            }
        });
        
        // Обработчик кнопки "Назад"
        btnBackward.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (currentScene > 0) {
                    currentScene--;
                    updateScene();
                }
            }
        });
    }
    
    private void updateScene() {
        // Обновляем изображение
        sceneImage.setImageResource(sceneImages[currentScene]);
        
        // Обновляем описание
        sceneDescription.setText(sceneDescriptions[currentScene]);
        
        // Управление видимостью кнопок
        btnBackward.setVisibility(currentScene == 0 ? View.INVISIBLE : View.VISIBLE);
        btnForward.setVisibility(currentScene == totalScenes - 1 ? View.INVISIBLE : View.VISIBLE);
    }
}
