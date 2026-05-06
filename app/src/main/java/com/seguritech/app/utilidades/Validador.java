package com.seguritech.app.utilidades;

public class Validador {

    public static boolean camposLoginCompletos(String usuario, String contrasena) {
        return usuario != null && contrasena != null
                && !usuario.trim().isEmpty()
                && !contrasena.trim().isEmpty();
    }

    public static boolean credencialesValidas(String usuario, String contrasena) {
        return "admin".equals(usuario) && "1234".equals(contrasena);
    }

    public static boolean campoNoVacio(String valor) {
        return valor != null && !valor.trim().isEmpty();
    }

    public static boolean telefonoValido(String telefono) {
        return telefono != null && telefono.matches("[0-9]+");
    }
}