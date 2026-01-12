package com.example.project;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Showname extends AppCompatActivity {

    TextView myshowName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_showname);

        myshowName = findViewById(R.id.showName);

        final SharedPreferences sp = this.getSharedPreferences("shared_name", Context.MODE_PRIVATE);

        String name = sp.getString("my_name","");
        myshowName.setText(name+"!");

        ObjectAnimator fadeIn = ObjectAnimator.ofFloat(myshowName, "alpha", 0f, 1f);
        fadeIn.setDuration(1000);
        fadeIn.start();

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(Showname.this, Cycle.class);
                startActivity(intent);
                finish();
            }
        }, 2000);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}