package com.example.loginregistroapp.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.loginregistroapp.R;
import com.example.loginregistroapp.data.LocalDatabase;

public class MainActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private Button btnLogin;
    private TextView tvIrARegistro;
    private LocalDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        database = new LocalDatabase(this);

        etEmail = findViewById(R.id.etEmailLogin);
        etPassword = findViewById(R.id.etPasswordLogin);
        btnLogin = findViewById(R.id.btnLogin);
        tvIrARegistro = findViewById(R.id.tvIrARegistro);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String emailIngresado = etEmail.getText().toString().trim();
                String passwordIngresada = etPassword.getText().toString().trim();

                String emailGuardado = database.obtenerEmail();
                String passwordGuardada = database.obtenerPassword();

                if (emailIngresado.isEmpty() || passwordIngresada.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Ingresa tus datos de acceso", Toast.LENGTH_SHORT).show();
                } else if (emailIngresado.equals(emailGuardado) && passwordIngresada.equals(passwordGuardada)) {
                    Toast.makeText(MainActivity.this, "¡Bienvenido! Inicio de sesión exitoso", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(MainActivity.this, "Correo o contraseña incorrectos", Toast.LENGTH_SHORT).show();
                }
            }
        });

        tvIrARegistro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, RegistroActivity.class);
                startActivity(intent);
            }
        });
    }
}