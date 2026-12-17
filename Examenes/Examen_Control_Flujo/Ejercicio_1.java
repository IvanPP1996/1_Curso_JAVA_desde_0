// Librería para ingresar datos por consola
import java.util.Scanner;

public class Ejercicio_1 {
    public static void main(String[] args) {
        /*
         * Ejercicio 1: Evaluador de Aprobación (if - else if - else)
         * 
         * Escribe un algoritmo en Java dentro de un método `main` que evalúe si un
         * estudiante aprueba o reprueba una asignatura según dos variables:
         * `double nota = 82.5;`
         * `int asistencia = 80;` *(porcentaje de 0 a 100)*
         ** 
         * Reglas de negocio:**
         * 1. Si la `asistencia` es menor a `75`, debe imprimir:
         * `"Reprobado por inasistencia"`.
         * 2. Si la `asistencia` es mayor o igual a `75`:
         * Si la `nota` es mayor o igual a `90`: imprimir `"Aprobado con Excelencia"`.
         * Si la `nota` está entre `70` y `89`: imprimir `"Aprobado"`.
         * Si la `nota` es menor a `70`: imprimir `"Reprobado por nota"`.
         */

        System.out.println("****************************************************");
        System.out.println("              Evaluador de Aprobación               ");
        System.out.println("****************************************************");

        Scanner dato = new Scanner(System.in);

        System.out.print("Ingrese la asistencia del estudiante: ");
        int asistencia = dato.nextInt();

        if (asistencia >= 75) {

            System.out.print("\nIngrese la nota del estudiante: ");
            double nota = dato.nextDouble();

            if (nota >= 90 && nota <= 100) {
                System.out.println("\nAprobado con Excelencia");
            } else if (nota >= 70 && nota < 90) {
                System.out.println("Aprobado");
            } else if (nota >= 0 && nota < 70) {
                System.out.println("Reprobado por nota");
            } else {
                System.out.println(
                        "¡¡¡ERROR!!!\nLa nota ingresada no corresponde a la escala que tiene permitido la escuela vuelve a intentar");
            }

        } else {

            System.out.println("Reprobado por inasistencia");

        }

        dato.close();
    }
}
