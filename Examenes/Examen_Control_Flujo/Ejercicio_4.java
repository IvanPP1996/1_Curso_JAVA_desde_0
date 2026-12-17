public class Ejercicio_4 {
    public static void main(String[] args) {
        /*
         * #### Ejercicio 4: Buscador en Arreglo (`for-each` y `break`)
         * 
         * Dado el siguiente arreglo de códigos:
         * 
         * ```
         * String[] codigos = {"PING", "LATENCY", "SUCCESS", "TARGET_FOUND", "ERROR",
         * "TIMEOUT"};
         * 
         * ```
         ** 
         * Requisitos:**
         * 
         * 1. Recorre el arreglo utilizando un bucle **for-each** (`for (String codigo :
         * codigos)`).
         * 2. En cada iteración, imprime `"Analizando: " + codigo`.
         * 3. Si el código actual es igual a `"TARGET_FOUND"` (usa
         * `.equals("TARGET_FOUND")`), imprime
         * `"¡Objetivo localizado! Deteniendo búsqueda."` y interrumpe el bucle
         * **inmediatamente** usando la sentencia **break**.
         */

        String[] codigos = {"PING", "LATENCY", "SUCCESS", "TARGET_FOUND", "ERROR", "TIMEOUT"};

        for (String codigo : codigos) {
            if (codigo.equals("TARGET_FOUND")) {
                System.out.println("¡Objetivo localizado! Deteniendo búsqueda.");
                break;
            } else {
                System.out.println("Analizando: " + codigo);
            }
        }
    }
}
