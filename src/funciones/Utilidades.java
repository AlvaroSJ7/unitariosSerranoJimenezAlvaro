package funciones;

/**
 * Clase de utilidades con diversas funciones
 * @author David
 *
 */
public class Utilidades {

    /**
     * Constante que contiene el número de horas de una joranda normal
     * {@value}
     */
    public static final int HORASJORNADA = 38;

    /**
     * Método de la clase que que indica la dificultad de una ruta en base a los kilometros y el desnivel del terreno
     * pasada como parámetro
     * @param distanciaKm double distancia recorrida
     * @param desnivelM el desnivel medio de la ruta
     * @return Una cadena de tipo String con el texto resultante (Fácil, Medio,...)
     * @throws ArithmeticException cuando la nota no está entre 0 y 10
     */
    public static String clasificaRuta(double distanciaKm, double desnivelM) {
        if (distanciaKm <= 0 || desnivelM < 0) {
            throw new IllegalArgumentException("Distancia debe ser > 0 y desnivel >= 0");
        }

        double dificultad = (distanciaKm * 10) + desnivelM;

        if (dificultad < 50) {
            return "Fácil";
        } else if (dificultad < 100) {
            return "Medio";
        } else if (dificultad < 150) {
            return "Difícil";
        } else if (dificultad < 250) {
            return "Muy difícil";
        } else {
            return "Extremo";
        }
    }

    /**
     * Método que calcula el salario del empleado. Pagando las horas normales (hasta
     * {@link HORASJORNADA} al precioHoras y las horas restantes a precioExtras)
     * @param numHoras int número de horas totales de la jornada
     * @param precioHoras double precio de la hora normal
     * @param precioExtras double precio de la hora extra
     * @return double con el salario total
     * @throws ArithmeticException cuando numHoras, precioHoras o precioExtras son cero
     *         o negativos
     */
    public static double calculaSalario(int numHoras, double precioHoras, double precioExtras) {
        int extras=0;
        int horas=numHoras;
        if (numHoras<=0 || precioHoras<=0 || precioExtras <= 0 ) {
            throw new ArithmeticException();
        }
        if (numHoras>HORASJORNADA) {
            extras = numHoras-HORASJORNADA;
            horas = HORASJORNADA;
        }
        return horas*precioHoras+extras*precioExtras;
    }


    /**
     * Función que ordena los elementos del vector por el método de inserción
     * El vector pasado como parámetro también quedará ordenado.
     * @param v int [] con los datos del vector
     * @return int [] con todos los elementos del vector ordenador
     */
    public static void ordenarInsercion(int[] arreglo) {
        for (int i = 1; i < arreglo.length; i++) {
            int auxiliar = arreglo[i];
            int j = i - 1;

            // Desplaza los elementos que son mayores que el auxiliar
            while (j >= 0 && arreglo[j] > auxiliar) {
                arreglo[j + 1] = arreglo[j];
                j--;
            }
            // Inserta el elemento en su posición correcta
            arreglo[j + 1] = auxiliar;
        }
    }

    /**
     * Devuelve el índice del primer elemento del array que sea mayor que el valor dado.
     * Si ningún elemento es mayor que el valor, devuelve -1.
     *
     * @param array   el array de enteros a buscar (puede estar vacío)
     * @param valor   el valor de comparación
     * @return        el índice del primer elemento > valor, o -1 si no existe
     */
    public static int primerMayor(int[] array, int valor) {
            // 1. Recorremos el array usando un bucle 'for' clásico.
            // Usamos 'i' porque necesitamos saber en qué posición estamos.
            for (int i = 0; i < array.length; i++) {

                // 2. Comparamos el elemento actual (array[i]) con el valor dado.
                if (array[i] > valor) {
                    // 3. ¡Lo encontramos! Devolvemos la posición (i) inmediatamente.
                    // Al hacer return, la función termina y no sigue buscando.
                    return i;
                }
            }

            // 4. Si el bucle termina y llegamos aquí, es que nunca entramos en el 'if'.
            // Significa que ningún número era mayor, así que devolvemos -1.
            return -1;
        }

    }

    /**
     * Cuenta cuántos elementos del array están dentro del rango [min, max],
     * incluyendo ambos extremos. Es decir, cuenta los elementos x tales que:
     * min <= x <= max.
     *
     * Si min > max, se lanza IllegalArgumentException.
     *
     * @param array el array de enteros a analizar (puede estar vacío)
     * @param min   el valor mínimo del rango (incluido)
     * @param max   el valor máximo del rango (incluido)
     * @return      el número de elementos del array que están dentro del rango [min, max]
     */
    public static int cuentaEnRango(int[] array, int min, int max) {
            // 1. Regla de seguridad: Si el min es mayor que el max, no tiene sentido.
            if (min > max) {
                throw new IllegalArgumentException("El valor mínimo no puede ser mayor que el máximo.");
            }

            // 2. Preparamos una variable para contar.
            int contador = 0;

            // 3. Recorremos el array elemento a elemento.
            // 'num' tomará el valor de cada elemento en cada vuelta del bucle.
            for (int num : array) {
                // 4. Comprobamos si el número está en el rango [min, max].
                if (num >= min && num <= max) {
                    contador++; // Si está, sumamos 1 al contador.
                }
            }

            // 5. Devolvemos el resultado final.
            return contador;
        }


