package com.seguritech.app.actividades;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import com.seguritech.app.R;
import com.seguritech.app.datos.RepositorioLocal;
import com.seguritech.app.modelo.VisitaTecnica;

import java.util.List;

public class HistorialActivity extends Activity {

    private TextView txtHistorial;
    private Button btnVolverHistorial;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historial);

        txtHistorial = findViewById(R.id.txtHistorial);
        btnVolverHistorial = findViewById(R.id.btnVolverHistorial);

        mostrarHistorial();

        btnVolverHistorial.setOnClickListener(view -> finish());
    }

    private void mostrarHistorial() {
        List<VisitaTecnica> visitas = RepositorioLocal.obtenerVisitas();

        if (visitas.isEmpty()) {
            txtHistorial.setText("No hay visitas registradas.");
            return;
        }

        StringBuilder historial = new StringBuilder();

        for (VisitaTecnica visita : visitas) {
            historial.append("Cliente: ").append(visita.getCliente()).append("\n");
            historial.append("Fecha: ").append(visita.getFecha()).append("\n");
            historial.append("Motivo: ").append(visita.getMotivo()).append("\n");
            historial.append("Detalle: ").append(visita.getDetalle()).append("\n");
            historial.append("Técnico: ").append(visita.getTecnico()).append("\n");
            historial.append("Observaciones: ").append(visita.getObservaciones()).append("\n");
            historial.append("-----------------------------\n\n");
        }

        txtHistorial.setText(historial.toString());
    }
}