package com.example.project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Login extends AppCompatActivity {

    Button mysigninBT, mysignupBT;
    EditText myuserlogin,mypasswordlogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        mysigninBT = findViewById(R.id.signinBT);
        mysignupBT = findViewById(R.id.signupBT);
        myuserlogin = findViewById(R.id.userlogin);
        mypasswordlogin = findViewById(R.id.passwordlogin);

        mysigninBT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = myuserlogin.getText().toString();
                String password = mypasswordlogin.getText().toString();

                if(username.isEmpty()) {
                    myuserlogin.setError("Username or Email is required!");
                } else if (password.isEmpty()) {
                    mypasswordlogin.setError("Password is required!");
                } else if (!username.equals("Admin") || !password.equals("12345678")) {
                    myuserlogin.setError("Invalid username or password!");
                    mypasswordlogin.setError("Invalid username or password!");
                }else {
                    Intent myintent = new Intent(getApplicationContext(), Name.class);
                    startActivity(myintent);
                }
            }
        });

        mysignupBT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent myintent = new Intent(getApplicationContext(), Signup.class);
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