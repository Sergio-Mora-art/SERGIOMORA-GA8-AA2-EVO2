package com.example.loginregistroapp.data;

import android.content.Context;
import android.content.SharedPreferences;

public class LocalDatabase {

    private static final String PREF_NAME = "UserPrefs";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_PASSWORD = "password";
    private SharedPreferences sharedPreferences;

    public LocalDatabase(Context context) {
        this.sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    // Método para guardar el usuario cuando se registra
    public void guardarUsuario(String email, String password) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(KEY_EMAIL, email);
        editor.putString(KEY_PASSWORD, password);
        editor.apply();
    }

    // Método para obtener el correo guardado
    public String obtenerEmail() {
        return sharedPreferences.getString(KEY_EMAIL, "");
    }

    // Método para obtener la contraseña guardada
    public String obtenerPassword() {
        return sharedPreferences.getString(KEY_PASSWORD, "");
    }
}
