package com.example.project;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Name extends AppCompatActivity {

    Button mytoShowBT;
    EditText myname;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_name);

        mytoShowBT = findViewById(R.id.toShowBT);
        myname = findViewById(R.id.name);

        final SharedPreferences sp = this.getSharedPreferences("shared_name", Context.MODE_PRIVATE);
        final SharedPreferences.Editor editor = sp.edit();

        mytoShowBT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = myname.getText().toString();

                if (!name.isEmpty()) {
                    editor.putString("my_name", name);
                    editor.apply();
                }

                Intent myintent = new Intent(getApplicationContext(), Showname.class);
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