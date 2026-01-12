package com.example.project;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.NumberPicker;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Cycle extends AppCompatActivity {

    NumberPicker mycycle;
    TextView myshowcycle;
    Button myNextBT;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cycle);

        mycycle = findViewById(R.id.cycle);
        myshowcycle = findViewById(R.id.showcycle);
        myNextBT = findViewById(R.id.NextBT);

        final SharedPreferences sp = this.getSharedPreferences("shared_name", Context.MODE_PRIVATE);
        final SharedPreferences.Editor editor = sp.edit();

        mycycle.setMaxValue(30);
        mycycle.setMinValue(21);

        mycycle.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() {
            @Override
            public void onValueChange(NumberPicker picker, int oldVal, int newVal) {
                myshowcycle.setText("The average length of your cycle is "+ newVal);
                editor.putInt("cycleLength", newVal);
                editor.apply();
            }
        });

        myNextBT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent myintent = new Intent(getApplicationContext(), Last_Peroid.class);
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