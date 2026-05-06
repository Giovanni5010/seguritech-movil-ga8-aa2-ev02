package com.seguritech.app.actividades;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import com.seguritech.app.MainActivity;
import com.seguritech.app.R;

public class DashboardActivity extends Activity {

    private Button btnClientes;
    private Button btnRegistrarVisita;
    private Button btnHistorial;
    private Button btnCerrarSesion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        btnClientes = findViewById(R.id.btnClientes);
        btnRegistrarVisita = findViewById(R.id.btnRegistrarVisita);
        btnHistorial = findViewById(R.id.btnHistorial);
        btnCerrarSesion = findViewById(R.id.btnCerrarSesion);

        btnClientes.setOnClickListener(view ->
                startActivity(new Intent(this, ClienteActivity.class)));

        btnRegistrarVisita.setOnClickListener(view ->
                startActivity(new Intent(this, RegistroVisitaActivity.class)));

        btnHistorial.setOnClickListener(view ->
                startActivity(new Intent(this, HistorialActivity.class)));

        btnCerrarSesion.setOnClickListener(view -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}