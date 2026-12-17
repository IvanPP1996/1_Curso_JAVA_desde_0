public class Ejercicio_3 {
    public static void main(String[] args) {
        /*
         * Ejercicio 3: Acumulador de Números Pares (`for` y `continue`)
         * 
         * Escribe un programa que sume únicamente los números **pares** comprendidos
         * entre el **1 y el 20** (ambos inclusive).
         *
         * Requisitos:**
         * 
         * 1. Usa un bucle `for` que vaya del `1` al `20`.
         * 2. Si el número actual es **impar** (puedes verificarlo con `numero % 2 !=
         * 0`), usa la sentencia **continue** para saltar esa iteración.
         * 3. Si el número es **par**, acumula su valor en una variable `sumaPares` e
         * imprime en consola: `"Sumando par: " + numero`.
         * 4. Al salir del bucle, imprime la suma total final.
         */

        int sumaPares = 0;

        for (int i = 1; i <= 20; i++) {
            if (i % 2 != 0) {
                continue;
            } else {
                System.out.println("Sumando par: " + i);
                sumaPares += i;
            }
        }
        System.out.println("La suma total de todos los números pares es: " + sumaPares);
    }
}
