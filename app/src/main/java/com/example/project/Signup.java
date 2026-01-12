package com.example.project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Signup extends AppCompatActivity {

    Button mycreateaccBT, mybacksigninBT;
    EditText myusersign, myemailsign, mypasswordsign;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signup);

        mycreateaccBT = findViewById(R.id.createaccBT);
        mybacksigninBT = findViewById(R.id.backsigninBT);
        myusersign = findViewById(R.id.usersign);
        myemailsign = findViewById(R.id.emailsign);
        mypasswordsign = findViewById(R.id.passwordsign);

        mycreateaccBT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = myusersign.getText().toString();
                String email = myemailsign.getText().toString();
                String password = mypasswordsign.getText().toString();

                if (username.isEmpty()) {
                    myusersign.setError("Username is required!");
                } else if (email.isEmpty()) {
                    myemailsign.setError("Email is required!");
                } else if (password.isEmpty()) {
                    mypasswordsign.setError("Password is required!");
                }else {
                    Toast.makeText(Signup.this, "Account created successfully", Toast.LENGTH_SHORT).show();

                    Intent myintent = new Intent(getApplicationContext(), Login.class);
                    startActivity(myintent);
                }
            }
        });

        mybacksigninBT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent myintent = new Intent(getApplicationContext(), Login.class);
                startActivity(myintent);
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}