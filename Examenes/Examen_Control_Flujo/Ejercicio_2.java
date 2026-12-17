import java.util.Scanner;

public class Ejercicio_2 {
    public static void main(String[] args) {
        /*
         * Ejercicio 2: Menú Interactivo (`switch` y `do-while`)
         * 
         * Crea la estructura de un menú interactivo simulado utilizando un bucle
         * `do-while` y la sentencia `switch`.
         *
         * Instrucciones:**
         * 
         * 1. Declara una variable `int opcion = 1;` (puedes cambiar manualmente su
         * valor para probar diferentes opciones).
         * 2. El bucle `do-while` debe ejecutarse mientras `opcion != 4`.
         * 3. Dentro del bucle, utiliza un `switch(opcion)` con los siguientes casos:
         * * Caso 1:** Imprimir `"Opción 1: Consultar Saldo"`.
         * * Caso 2:** Imprimir `"Opción 2: Depositar Dinero"`.
         * * Caso 3:** Imprimir `"Opción 3: Retirar Dinero"`.
         * * Caso 4:** Imprimir `"Saliendo del sistema... ¡Hasta luego!"`.
         * * Default:** Imprimir `"Opción no válida"`.
         * 4. *Pista:* Dentro del caso 4 o al final del bucle, asegúrate de actualizar
         * `opcion = 4;` para evitar un bucle infinito en tu prueba.
         */

        System.out.println("****************************************************");
        System.out.println("                 Menú interactivo                   ");
        System.out.println("****************************************************");

        Scanner dato = new Scanner(System.in);

        int opcion = 4;

        do {
            System.out.println("Menú\n1.Consultar Saldo\n2.Depositar Dinero\n3.Retirar Dinero\n4.Salir del sistema\"");
            opcion = dato.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Consultar Saldo");
                    break;
                case 2:
                    System.out.println("Depositar Dinero");
                    break;
                case 3:
                    System.out.println("Retirar Dinero");
                    break;
                case 4:
                    System.out.println("Saliendo del sistema... ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción invalida");
                    break;
            }

        } while (opcion != 4);

        dato.close();
    }
}
