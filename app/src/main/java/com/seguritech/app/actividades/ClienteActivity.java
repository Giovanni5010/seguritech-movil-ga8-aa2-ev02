package com.seguritech.app.actividades;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.seguritech.app.R;
import com.seguritech.app.datos.RepositorioLocal;
import com.seguritech.app.modelo.Cliente;
import com.seguritech.app.utilidades.Validador;

public class ClienteActivity extends Activity {

    private EditText edtNombre;
    private EditText edtIdentificacion;
    private EditText edtDireccion;
    private EditText edtTelefono;
    private EditText edtObservaciones;
    private Button btnGuardarCliente;
    private Button btnVolver;
    private TextView txtMensajeCliente;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cliente);

        edtNombre = findViewById(R.id.edtNombre);
        edtIdentificacion = findViewById(R.id.edtIdentificacion);
        edtDireccion = findViewById(R.id.edtDireccion);
        edtTelefono = findViewById(R.id.edtTelefono);
        edtObservaciones = findViewById(R.id.edtObservaciones);
        btnGuardarCliente = findViewById(R.id.btnGuardarCliente);
        btnVolver = findViewById(R.id.btnVolverCliente);
        txtMensajeCliente = findViewById(R.id.txtMensajeCliente);

        btnGuardarCliente.setOnClickListener(view -> guardarCliente());
        btnVolver.setOnClickListener(view -> finish());
    }

    private void guardarCliente() {
        String nombre = edtNombre.getText().toString().trim();
        String identificacion = edtIdentificacion.getText().toString().trim();
        String direccion = edtDireccion.getText().toString().trim();
        String telefono = edtTelefono.getText().toString().trim();
        String observaciones = edtObservaciones.getText().toString().trim();

        if (!Validador.campoNoVacio(nombre)
                || !Validador.campoNoVacio(identificacion)
                || !Validador.campoNoVacio(direccion)
                || !Validador.campoNoVacio(telefono)) {

            txtMensajeCliente.setText("Debe completar los campos obligatorios.");
            return;
        }

        if (!Validador.telefonoValido(telefono)) {
            txtMensajeCliente.setText("El teléfono debe contener solo números.");
            return;
        }

        Cliente cliente = new Cliente(nombre, identificacion, direccion, telefono, observaciones);
        RepositorioLocal.agregarCliente(cliente);

        txtMensajeCliente.setText("Cliente registrado correctamente.");

        edtNombre.setText("");
        edtIdentificacion.setText("");
        edtDireccion.setText("");
        edtTelefono.setText("");
        edtObservaciones.setText("");
    }
}