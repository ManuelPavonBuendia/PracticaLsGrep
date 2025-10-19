package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class TestGrepLs {

    private Grep grep;
    private Ls ls;

    @BeforeEach
    public void setUp() {
        grep = new Grep();
        ls = new Ls();
    }

    @Test
    public void testGrepFiltraCorrectamente() throws Exception {
        String entrada = "Hola\nMundo\nCasa\nPerro";
        String salida = grep.ejecutarGrep(entrada, "a");
        String esperado = "Hola\n" + //
                "Casa\n";
        assertEquals(esperado, salida);
    }

    @Test
    public void testLsDevuelveContenido() throws Exception {
        final String ruta="/home/usuario";
        final String verificar ="Verificar salida de LS";
        final String salidanula="La salida no debería ser null";
        final String salidavacia ="La salida no debería estar vacía";
        String listado= ls.ejecutarLs(ruta);


        assertAll(verificar,
                () -> assertNotNull(listado, salidanula),
                () -> assertFalse(listado.isEmpty(), salidavacia));
    }
}
