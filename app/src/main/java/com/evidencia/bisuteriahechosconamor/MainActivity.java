package com.evidencia.bisuteriahechosconamor;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.evidencia.bisuteriahechosconamor.data.local.PrefsManager;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        PrefsManager prefsManager = new PrefsManager(this);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(64, 64, 64, 64);

        TextView tvWelcome = new TextView(this);
        tvWelcome.setText("¡Bienvenida de nuevo!");
        tvWelcome.setTextSize(24);
        tvWelcome.setGravity(Gravity.CENTER);
        tvWelcome.setPadding(0, 0, 0, 32);
        layout.addView(tvWelcome);

        TextView tvUser = new TextView(this);
        tvUser.setText("Usuario: " + prefsManager.getUsername());
        tvUser.setTextSize(18);
        tvUser.setPadding(0, 0, 0, 64);
        layout.addView(tvUser);

        Button btnLogout = new Button(this);
        btnLogout.setText("Cerrar Sesión");
        btnLogout.setBackgroundTintList(android.content.res.ColorStateList.valueOf(0xFF9C27B0));
        btnLogout.setTextColor(android.graphics.Color.WHITE);
        btnLogout.setOnClickListener(v -> {
            prefsManager.logout();
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
        layout.addView(btnLogout);

        setContentView(layout);
    }
}
