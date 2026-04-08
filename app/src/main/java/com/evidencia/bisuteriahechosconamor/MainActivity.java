package com.evidencia.bisuteriahechosconamor;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView tv = new TextView(this);
        tv.setText("Bienvenida, Marcela. Login correcto.");
        tv.setTextSize(20);
        setContentView(tv);
    }
}
