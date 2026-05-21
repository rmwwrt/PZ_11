package com.example.a11pz_animation;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ссылка на солнце
        ImageView sunImageView = findViewById(R.id.sun);

        // Загружаем анимацию
        Animation sunRiseAnimation = AnimationUtils.loadAnimation(this, R.anim.sun_rise);

        // Запускаем анимацию
        sunImageView.startAnimation(sunRiseAnimation);

        // Ссылка на часы
        ImageView clockImageView = findViewById(R.id.clock);
        // Анимация для вращения часов
        Animation clockTurnAnimation = AnimationUtils.loadAnimation(this, R.anim.clock_turn);
        // Запускаем анимацию часов
        clockImageView.startAnimation(clockTurnAnimation);

        // Ссылка на часовую стрелку
        ImageView hourHandImageView = findViewById(R.id.hour_hand);
        // Анимация для часовой стрелки
        Animation hourTurnAnimation = AnimationUtils.loadAnimation(this, R.anim.hour_turn);
        // Запускаем анимацию
        hourHandImageView.startAnimation(hourTurnAnimation);
    }
}
