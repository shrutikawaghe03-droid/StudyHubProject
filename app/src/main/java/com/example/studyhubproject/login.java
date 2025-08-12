package com.example.studyhubproject;

import static android.widget.Toast.LENGTH_SHORT;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;


public class login extends AppCompatActivity {

    ImageView back;
    TextView signup;
    Button login;
    TextInputEditText e1, e2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        back=findViewById(R.id.Login_back_button);
        back.setOnClickListener(view -> {
            Intent intent=new Intent(login.this, splash.class);
            startActivity(intent);
        });

        signup=findViewById(R.id.Login_signup);
        signup.setOnClickListener(view -> {
            Intent intent=new Intent(login.this, Register.class);
            startActivity(intent);
        });

        e1=findViewById(R.id.email_id);
        e2=findViewById(R.id.password);

        login=findViewById(R.id.Login_Button);
        login.setOnClickListener(v -> {

            String s1= e1.getText().toString().trim();
            String s2= e2.getText().toString().trim();
            int l1=e2.length();

            if (s1.isEmpty() || s2.isEmpty())
            {
                Toast.makeText(login.this, "All fields are required !",LENGTH_SHORT).show();
            }
            else if (l1<6)
            {
                Toast.makeText(login.this, "Password must contain 6 digits !", LENGTH_SHORT).show();
            }
            else
            {
                Toast.makeText(login.this, "Logged in successfully !!",LENGTH_SHORT).show();
                Intent intent=new Intent(login.this, Dashboard.class);
                startActivity(intent);
            }
        });

    }
}