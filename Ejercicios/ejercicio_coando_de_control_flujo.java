
// Librería para insertar datos desde el terminal
import java.util.Scanner;

public class ejercicio_coando_de_control_flujo {
    public static void main(String[] args) {
        /*
         * Crea un algoritmo de dos opciones calculadora (que realice una suma) y otra
         * opcion hackear la nasa (# ## ### #### Haz hackeado el sistema)
         */

        Scanner escaneo = new Scanner(System.in);
        System.out.print(
                "Ingresa una de las siguientes opciones:\n1. Calculadora (suma de dos numeros).\n2. Hackear la nasa.\n\nEliga la opción: ");
        int opcion = escaneo.nextInt();

        switch (opcion) {
            case 1:
                System.out.print("\nIngrese el primer número: ");
                int num_1 = escaneo.nextInt();
                System.out.print("\nIngrese el segundo número: ");
                int num_2 = escaneo.nextInt();

                System.out.println(num_1 + " + " + num_2 + " = " + (num_1 + num_2));
                break;
            case 2:
                System.out.print("#\n##\n###\n####\nHaz hackeado el sistema");
                break;
            default:
                System.out.println("Opción invalida");
                break;
        }
    }
}
