package com.evidencia.bisuteriahechosconamor;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.evidencia.bisuteriahechosconamor.data.model.User;
import com.evidencia.bisuteriahechosconamor.data.repository.LoginRepository;

public class RegisterActivity extends AppCompatActivity {

    private EditText edtNombre, edtEmail, edtTelefono, edtUsuario, edtPassword;
    private Button btnRegistrar;
    private TextView txtVolverLogin;
    private LoginRepository loginRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        loginRepository = LoginRepository.getInstance();

        edtNombre = findViewById(R.id.edtNombre);
        edtEmail = findViewById(R.id.edtEmail);
        edtTelefono = findViewById(R.id.edtTelefono);
        edtUsuario = findViewById(R.id.edtUsuario);
        edtPassword = findViewById(R.id.edtPassword);
        btnRegistrar = findViewById(R.id.btnRegistrar);
        txtVolverLogin = findViewById(R.id.txtVolverLogin);

        btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registrarUsuario();
            }
        });

        txtVolverLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void registrarUsuario() {
        String nombre = edtNombre.getText().toString().trim();
        String email = edtEmail.getText().toString().trim();
        String telefono = edtTelefono.getText().toString().trim();
        String usuario = edtUsuario.getText().toString().trim();
        String password = edtPassword.getText().toString().trim();

        boolean isValid = true;

        if (nombre.isEmpty()) {
            edtNombre.setError(getString(R.string.error_campo_obligatorio));
            isValid = false;
        }

        if (email.isEmpty()) {
            edtEmail.setError(getString(R.string.error_campo_obligatorio));
            isValid = false;
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            edtEmail.setError(getString(R.string.error_email_invalido));
            isValid = false;
        }

        if (usuario.isEmpty()) {
            edtUsuario.setError(getString(R.string.error_campo_obligatorio));
            isValid = false;
        }

        if (password.isEmpty()) {
            edtPassword.setError(getString(R.string.error_campo_obligatorio));
            isValid = false;
        }

        if (!isValid) return;

        if (loginRepository.isUsernameTaken(usuario)) {
            edtUsuario.setError(getString(R.string.error_usuario_existe));
            return;
        }

        User newUser = new User(nombre, email, telefono, usuario, password);
        loginRepository.registerUser(newUser);

        Toast.makeText(this, "Registro exitoso", Toast.LENGTH_SHORT).show();
        finish();
    }
}
