package com.example.studyhubproject;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;


public class splash_screen extends AppCompatActivity {

    AppCompatImageView splash_logo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash_screen);

        splash_logo=findViewById(R.id.splash_logo);

        new Handler(android.os.Looper.getMainLooper()).postDelayed(() -> {
            Animation animation = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.scale);

            splash_logo.startAnimation(animation);
            Intent intent = new Intent(splash_screen.this, splash.class);

            startActivity(intent);
            finish();
        }, 3000);


    }
}