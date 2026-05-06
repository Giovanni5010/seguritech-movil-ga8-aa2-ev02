package com.seguritech.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.seguritech.app.actividades.DashboardActivity;
import com.seguritech.app.utilidades.Validador;

public class MainActivity extends Activity {

    private EditText edtUsuario;
    private EditText edtContrasena;
    private Button btnIngresar;
    private TextView txtMensaje;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtUsuario = findViewById(R.id.edtUsuario);
        edtContrasena = findViewById(R.id.edtContrasena);
        btnIngresar = findViewById(R.id.btnIngresar);
        txtMensaje = findViewById(R.id.txtMensaje);

        btnIngresar.setOnClickListener(view -> validarAcceso());
    }

    private void validarAcceso() {
        String usuario = edtUsuario.getText().toString().trim();
        String contrasena = edtContrasena.getText().toString().trim();

        if (!Validador.camposLoginCompletos(usuario, contrasena)) {
            txtMensaje.setText("Debe ingresar usuario y contraseña.");
            return;
        }

        if (Validador.credencialesValidas(usuario, contrasena)) {
            Intent intent = new Intent(MainActivity.this, DashboardActivity.class);
            startActivity(intent);
        } else {
            txtMensaje.setText("Usuario o contraseña incorrectos.");
        }
    }
}