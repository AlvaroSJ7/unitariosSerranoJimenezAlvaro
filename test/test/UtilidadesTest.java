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

@Test
void testPrimerMayor() {
    int[] v = { 1, 3, 5, 2, 7 };
    assertEquals(1, Utilidades.primerMayor(v, 2)); // el 3 es el primero > 2

    int[] vTodosMenores = { 1, 2, 3 };
    assertEquals(-1, Utilidades.primerMayor(vTodosMenores, 5)); // ningún elemento > 5

    int[] vPrimerElemento = { 10, 2, 3, 4 };
    assertEquals(0, Utilidades.primerMayor(vPrimerElemento, 5)); // el 10 es el primero > 5

    int[] vNegativos = { -5, -2, 0, 3, 1 };
    assertEquals(3, Utilidades.primerMayor(vNegativos, 2)); // el 3 es el primero > 2

    int[] vVacio = {};
    assertEquals(-1, Utilidades.primerMayor(vVacio, 1));
}

@Test
void testCuentaEnRango() {
    int[] v = { 1, 3, 5, 7, 9 };
    assertEquals(3, Utilidades.cuentaEnRango(v, 3, 7)); // 3, 5, 7

    int[] vTodosEnRango = { 2, 3, 4, 5 };
    assertEquals(4, Utilidades.cuentaEnRango(vTodosEnRango, 1, 10)); // todos están en [1, 10]

    int[] vNingunoEnRango = { 1, 2, 3 };
    assertEquals(0, Utilidades.cuentaEnRango(vNingunoEnRango, 5, 10)); // ninguno está en [5, 10]

    int[] vNegativos = { -5, -2, 0, 3, 5 };
    assertEquals(2, Utilidades.cuentaEnRango(vNegativos, -2, 2)); // -2 y 0

    int[] vVacio = {};
    assertEquals(0, Utilidades.cuentaEnRango(vVacio, 1, 5));

    int[] vValidacion = { 1, 2, 3, 4 };
    assertThrows(IllegalArgumentException.class, () -> {
        Utilidades.cuentaEnRango(vValidacion, 5, 2); // min > max no es válido
    });
}

