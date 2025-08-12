package com.example.studyhubproject;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;


public class splash extends AppCompatActivity {

    Button login,reg;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);

        login=findViewById(R.id.sign_in_btn);
        reg=findViewById(R.id.create_acc);

        login.setOnClickListener(view -> {
            Intent intent=new Intent(splash.this, login.class);
            startActivity(intent);
        });

        reg.setOnClickListener(view -> {
            Intent intent=new Intent(splash.this, Register.class);
            startActivity(intent);
        });

    }

}