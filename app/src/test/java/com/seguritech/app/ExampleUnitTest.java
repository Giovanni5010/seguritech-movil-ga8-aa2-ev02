package com.seguritech.app;

import com.seguritech.app.utilidades.Validador;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class ExampleUnitTest {

    @Test
    public void camposLoginCompletos_retornaTrue_cuandoUsuarioYContrasenaTienenDatos() {
        boolean resultado = Validador.camposLoginCompletos("admin", "1234");
        assertTrue(resultado);
    }

    @Test
    public void camposLoginCompletos_retornaFalse_cuandoUsuarioEstaVacio() {
        boolean resultado = Validador.camposLoginCompletos("", "1234");
        assertFalse(resultado);
    }

    @Test
    public void credencialesValidas_retornaTrue_cuandoDatosSonCorrectos() {
        boolean resultado = Validador.credencialesValidas("admin", "1234");
        assertTrue(resultado);
    }

    @Test
    public void credencialesValidas_retornaFalse_cuandoDatosSonIncorrectos() {
        boolean resultado = Validador.credencialesValidas("tecnico", "0000");
        assertFalse(resultado);
    }

    @Test
    public void campoNoVacio_retornaTrue_cuandoTextoTieneContenido() {
        boolean resultado = Validador.campoNoVacio("Cliente prueba");
        assertTrue(resultado);
    }

    @Test
    public void telefonoValido_retornaTrue_cuandoSoloTieneNumeros() {
        boolean resultado = Validador.telefonoValido("3001234567");
        assertTrue(resultado);
    }

    @Test
    public void telefonoValido_retornaFalse_cuandoTieneLetras() {
        boolean resultado = Validador.telefonoValido("300ABC4567");
        assertFalse(resultado);
    }
}