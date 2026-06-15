package test;

import funciones.Utilidades;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class UtilidadesTest {

    @Test
    void testClasificaRuta() {
        // Casos normales
        assertEquals("Fácil", Utilidades.clasificaRuta(2, 5)); // 25 < 50
        assertEquals("Medio", Utilidades.clasificaRuta(5, 10)); // 60
        assertEquals("Extremo", Utilidades.clasificaRuta(30, 10)); // 310

        // Caso límite (lanzamiento de excepción)
        assertThrows(IllegalArgumentException.class, () -> {
            Utilidades.clasificaRuta(-1, 10);
        });
    }

    @Test
    void testCalculaSalario() {
        // Jornada normal (38 horas * 10€/h = 380)
        assertEquals(380.0, Utilidades.calculaSalario(38, 10.0, 15.0));

        // Jornada con extras (38 normales + 2 extras = 380 + 30 = 410)
        assertEquals(410.0, Utilidades.calculaSalario(40, 10.0, 15.0));

        // Validación de errores
        assertThrows(ArithmeticException.class, () -> {
            Utilidades.calculaSalario(0, 10.0, 15.0);
        });
    }

    @Test
    void testOrdenarInsercion() {
        int[] v = {5, 2, 8, 1};
        Utilidades.ordenarInsercion(v);
        assertArrayEquals(new int[]{1, 2, 5, 8}, v);

        // Caso vector vacío
        int[] vVacio = {};
        Utilidades.ordenarInsercion(vVacio);
        assertEquals(0, vVacio.length);
    }
}