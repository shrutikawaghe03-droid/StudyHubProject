package com.example.studyhubproject;

import static android.widget.Toast.LENGTH_SHORT;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Objects;

public class Register extends AppCompatActivity {

    ImageView back;
    Button signup;
    TextInputEditText n1,e1,m1,p1,cp1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        back=findViewById(R.id.Register_back_button);
        back.setOnClickListener(view -> {
            Intent intent=new Intent(Register.this, splash.class);
            startActivity(intent);
        });

        n1=findViewById(R.id.name_input);
        e1=findViewById(R.id.email_input);
        m1=findViewById(R.id.phone_input);
        p1=findViewById(R.id.password_input);
        cp1=findViewById(R.id.confirm_password);

        signup=findViewById(R.id.Resister_signup);
        signup.setOnClickListener(v -> {

            String s1= n1.getText().toString().trim();
            String s2= e1.getText().toString().trim();
            String s3= m1.getText().toString().trim();
            String s4= p1.getText().toString().trim();
            String s5= cp1.getText().toString().trim();

            int lp=s4.length();
            int lm=s3.length();


            if(s1.isEmpty() || s2.isEmpty() || s3.isEmpty() || s4.isEmpty() || s5.isEmpty())
            {
                Toast.makeText(Register.this, "All fields are required !",LENGTH_SHORT).show();
            }
            else if(!(s2.endsWith("@gmail.com")))
            {
                Toast.makeText(Register.this,"Email ID should follow standard format !",LENGTH_SHORT).show();
            }
            else if(lm != 10)
            {
                Toast.makeText(Register.this, "Mobile no. must be 10 digits !",LENGTH_SHORT).show();
            }
            else if (lp<6)
            {
                Toast.makeText(Register.this, "Password must contain 6 characters !",LENGTH_SHORT).show();
            }
            else if (!s4.equals(s5))
            {
                Toast.makeText(Register.this, "Password doesn't match !",LENGTH_SHORT).show();
            }
            else
            {
                SharedPreferences sharedPreferences=getSharedPreferences("RegisterDetails",MODE_PRIVATE);
                SharedPreferences.Editor editor=sharedPreferences.edit();
                editor.putString("Full Name", s1);
                editor.putString("Email ID", s2);
                editor.putString("Mobile No.", s3);
                editor.putString("Password", s4);
                editor.apply();

                Toast.makeText(Register.this,"Signed up successfully !!",LENGTH_SHORT).show();
                Intent intent=new Intent(Register.this, login.class);
                startActivity(intent);
            }
        });

    }
}
