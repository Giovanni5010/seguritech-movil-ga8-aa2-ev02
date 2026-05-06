package com.seguritech.app.actividades;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.seguritech.app.R;
import com.seguritech.app.datos.RepositorioLocal;
import com.seguritech.app.modelo.VisitaTecnica;
import com.seguritech.app.utilidades.Validador;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class RegistroVisitaActivity extends Activity {

    private EditText edtClienteVisita;
    private EditText edtMotivo;
    private EditText edtDetalle;
    private EditText edtObservacionesVisita;
    private EditText edtTecnico;
    private Button btnGuardarVisita;
    private Button btnVolverVisita;
    private TextView txtMensajeVisita;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro_visita);

        edtClienteVisita = findViewById(R.id.edtClienteVisita);
        edtMotivo = findViewById(R.id.edtMotivo);
        edtDetalle = findViewById(R.id.edtDetalle);
        edtObservacionesVisita = findViewById(R.id.edtObservacionesVisita);
        edtTecnico = findViewById(R.id.edtTecnico);
        btnGuardarVisita = findViewById(R.id.btnGuardarVisita);
        btnVolverVisita = findViewById(R.id.btnVolverVisita);
        txtMensajeVisita = findViewById(R.id.txtMensajeVisita);

        btnGuardarVisita.setOnClickListener(view -> guardarVisita());
        btnVolverVisita.setOnClickListener(view -> finish());
    }

    private void guardarVisita() {
        String cliente = edtClienteVisita.getText().toString().trim();
        String motivo = edtMotivo.getText().toString().trim();
        String detalle = edtDetalle.getText().toString().trim();
        String observaciones = edtObservacionesVisita.getText().toString().trim();
        String tecnico = edtTecnico.getText().toString().trim();

        if (!Validador.campoNoVacio(cliente)
                || !Validador.campoNoVacio(motivo)
                || !Validador.campoNoVacio(detalle)
                || !Validador.campoNoVacio(tecnico)) {

            txtMensajeVisita.setText("Debe completar los campos obligatorios.");
            return;
        }

        String fecha = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(new Date());

        VisitaTecnica visita = new VisitaTecnica(cliente, motivo, detalle, observaciones, tecnico, fecha);
        RepositorioLocal.agregarVisita(visita);

        txtMensajeVisita.setText("Visita técnica registrada correctamente.");

        edtClienteVisita.setText("");
        edtMotivo.setText("");
        edtDetalle.setText("");
        edtObservacionesVisita.setText("");
        edtTecnico.setText("");
    }
}