
// Librería para solicitar datos desde la consola
import java.util.Scanner;

public class ejercicio_calculadora_1 {
    public static void main(String[] args) {
        /*
         * Crear una calculadora que reciba dos números y luego imprima el resultado de
         * la suma de estos dos números
         */

        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++");
        System.out.println("Calculadora de dos números");
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa el primer número: ");
        int num1 = scanner.nextInt();
        System.out.print("Ingresa el segundo número: ");
        int num2 = scanner.nextInt();

        int suma = num1 + num2;
        System.out.println("La suma de los dos numeros " + num1 + " + " + num2 + " = " + suma);
    }
}
