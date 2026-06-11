package com.example.loginregistroapp.presentation;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.loginregistroapp.R;
import com.example.loginregistroapp.data.LocalDatabase;

public class RegistroActivity extends AppCompatActivity {

    private EditText etNombre, etEmail, etPassword;
    private Button btnRegistrar;
    private TextView tvVolverALogin;
    private LocalDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        // Inicializamos la base de datos local
        database = new LocalDatabase(this);

        // Enlazamos los componentes visuales del XML
        etNombre = findViewById(R.id.etNombreRegistro);
        etEmail = findViewById(R.id.etEmailRegistro);
        etPassword = findViewById(R.id.etPasswordRegistro);
        btnRegistrar = findViewById(R.id.btnRegistrar);
        tvVolverALogin = findViewById(R.id.tvVolverALogin);

        // Acción del botón Registrar
        btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = etNombre.getText().toString().trim();
                String email = etEmail.getText().toString().trim();
                String password = etPassword.getText().toString().trim();

                // Validación simple de campos vacíos
                if (nombre.isEmpty() || email.isEmpty() || password.isEmpty()) {
                    Toast.makeText(RegistroActivity.this, "Por favor llena todos los campos", Toast.LENGTH_SHORT).show();
                } else {
                    // Guardamos los datos de forma persistente
                    database.guardarUsuario(email, password);
                    Toast.makeText(RegistroActivity.this, "¡Usuario registrado con éxito!", Toast.LENGTH_SHORT).show();

                    // Cerramos esta pantalla para volver al Login automáticamente
                    finish();
                }
            }
        });

        // Acción por si el usuario le da clic a "Inicia sesión aquí"
        tvVolverALogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Cierra el registro y vuelve a la pantalla anterior
            }
        });
    }
}
