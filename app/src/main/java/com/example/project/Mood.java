package com.example.project;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Mood extends AppCompatActivity {

    ImageView mymoodImg;
    ImageButton myhappyBT, myangryBT, mydepressBT, myboredBT, mysadBT, mysurpriseBT, mybacktoHome;
    Button mysuggestBT;

    private String selectedMood = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_mood);

        mymoodImg = findViewById(R.id.moodImg);
        myhappyBT = findViewById(R.id.happyBT);
        myangryBT = findViewById(R.id.angryBT);
        mydepressBT = findViewById(R.id.depressBT);
        myboredBT = findViewById(R.id.boredBT);
        mysadBT = findViewById(R.id.sadBT);
        mysurpriseBT = findViewById(R.id.surpriseBT);
        mysuggestBT = findViewById(R.id.suggestBT);
        mybacktoHome =findViewById(R.id.backtoHome);

        final SharedPreferences sp = this.getSharedPreferences("shared_name", Context.MODE_PRIVATE);
        final SharedPreferences.Editor editor = sp.edit();

        myhappyBT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mymoodImg.setImageDrawable(ContextCompat.getDrawable(getApplicationContext(), R.drawable.happy));
                selectedMood = "happy";
            }
        });

        myangryBT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mymoodImg.setImageDrawable(ContextCompat.getDrawable(getApplicationContext(), R.drawable.angry));
            }
        });

        mydepressBT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mymoodImg.setImageDrawable(ContextCompat.getDrawable(getApplicationContext(), R.drawable.depressed));
            }
        });

        myboredBT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mymoodImg.setImageDrawable(ContextCompat.getDrawable(getApplicationContext(), R.drawable.bored));
            }
        });

        mysadBT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mymoodImg.setImageDrawable(ContextCompat.getDrawable(getApplicationContext(), R.drawable.sad));
                selectedMood = "sad";
            }
        });

        mysurpriseBT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mymoodImg.setImageDrawable(ContextCompat.getDrawable(getApplicationContext(), R.drawable.surprise));
            }
        });

        mybacktoHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent myintent = new Intent(getApplicationContext(), Home.class);
                startActivity(myintent);
            }
        });

        mysuggestBT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent myintent = null;
                switch (selectedMood) {
                    case "happy":
                        myintent = new Intent(getApplicationContext(), Happy.class);
                        break;
                    case "sad":
                        myintent = new Intent(getApplicationContext(), Sad.class);
                        break;
                }
                if (myintent != null) {
                    startActivity(myintent);
                }
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}