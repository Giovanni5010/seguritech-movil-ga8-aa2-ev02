package com.seguritech.app.datos;

import com.seguritech.app.modelo.Cliente;
import com.seguritech.app.modelo.VisitaTecnica;

import java.util.ArrayList;
import java.util.List;

public class RepositorioLocal {

    private static final List<Cliente> clientes = new ArrayList<>();
    private static final List<VisitaTecnica> visitas = new ArrayList<>();

    public static void agregarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public static List<Cliente> obtenerClientes() {
        return clientes;
    }

    public static void agregarVisita(VisitaTecnica visita) {
        visitas.add(visita);
    }

    public static List<VisitaTecnica> obtenerVisitas() {
        return visitas;
    }
}
