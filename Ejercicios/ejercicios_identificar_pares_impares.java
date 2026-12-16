
// Libreria para insertar datos en terminal
import java.util.Scanner;

public class ejercicios_identificar_pares_impares {
    public static void main(String[] args) {

        /*
         * Crear un algoritmo que identifique los números pares e impares y que tambien
         * muestre cuando son divisibles por 3 y 4 y si ambos son divisibles por 3 y 4
         * mostrar
         */

        Scanner escaneo = new Scanner(System.in);

        System.out.print("Ingresa un número: ");
        int numero = escaneo.nextInt();

        if (numero % 2 == 0) {
            if (numero % 4 == 0 && numero % 3 == 0) {
                System.out.println("El número es par.\nEs divisible por 3 y 4");
            } else if (numero % 3 == 0) {
                System.out.println("El número es par.\nEs divisible por 3");
            } else if (numero % 4 == 0) {
                System.out.println("El número es par.\nEs divisible por 4");
            } else {
                System.out.println("El número es par");
            }
        } else {
            String impar = (numero % 3 == 0 && numero % 2 != 0) ? "El número es impar.\nEs divisible por 3" : "El número es impar.";
            System.out.println(impar);
        }

    }
}
