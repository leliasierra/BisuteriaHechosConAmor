package com.evidencia.bisuteriahechosconamor;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.evidencia.bisuteriahechosconamor.data.local.PrefsManager;
import com.evidencia.bisuteriahechosconamor.data.repository.LoginRepository;

public class LoginActivity extends AppCompatActivity {

    private EditText edtUsuario;
    private EditText edtPassword;
    private Button btnLogin;
    private android.widget.TextView txtRegistro;
    private PrefsManager prefsManager;
    private LoginRepository loginRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        prefsManager = new PrefsManager(this);
        loginRepository = LoginRepository.getInstance();

        // Si ya está logueado, ir directo a MainActivity
        if (prefsManager.isLoggedIn()) {
            startMainActivity();
            return;
        }

        setContentView(R.layout.activity_login);

        edtUsuario = findViewById(R.id.edtUsuario);
        edtPassword = findViewById(R.id.edtPassword);
        btnLogin = findViewById(R.id.btnLogin);
        txtRegistro = findViewById(R.id.txtRegistro);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String usuario = edtUsuario.getText().toString().trim();
                String contrasena = edtPassword.getText().toString().trim();

                boolean isValid = true;
                if (usuario.isEmpty()) {
                    edtUsuario.setError(getString(R.string.error_campo_obligatorio));
                    isValid = false;
                }
                if (contrasena.isEmpty()) {
                    edtPassword.setError(getString(R.string.error_campo_obligatorio));
                    isValid = false;
                }

                if (!isValid) return;

                if (loginRepository.authenticate(usuario, contrasena)) {
                    prefsManager.setLoggedIn(true, usuario);
                    startMainActivity();
                } else {
                    Toast.makeText(LoginActivity.this,
                            "Usuario o contraseña incorrectos",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        txtRegistro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
                startActivity(intent);
            }
        });
    }

    private void startMainActivity() {
        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}
