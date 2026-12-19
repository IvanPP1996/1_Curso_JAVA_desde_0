
// Librería para intorudcir datos desde la terminal
import java.util.Scanner;

public class Ejercicios_metodos {
    public static void main(String[] args) {

        Scanner dato = new Scanner(System.in);

        /*
         * Ejercicio 1: Método Simple de Cálculo
         * 
         * Crea un método estático llamado `calcularAreaRectangulo` que reciba dos
         * parámetros (`double base`, `double altura`) y retorne el área del rectángulo
         * (`base * altura`).
         */

        /*
         * System.out.print("Ingrese el valor de la base: ");
         * double base = dato.nextDouble();
         * System.out.print("Ingrese el valor de la altura: ");
         * double altura = dato.nextDouble();
         * 
         * System.out.println("El área es = " + calcularAreaRectangulo(base, altura));
         * 
         * dato.close();
         */

        /*
         * Ejercicio 2: Verificador Booleano
         * 
         * Crea un método estático llamado `esPar` que reciba un entero (`int numero`) y
         * retorne `true` si el número es par, o `false` si es impar.
         */

        /*
         * System.out.print("Digite el número: ");
         * int num = dato.nextInt();
         * 
         * System.out.println(esPar(num));
         */

        /*
         * Ejercicio 3: Conversor de Temperatura
         * Crea un método estático llamado celsiusAFahrenheit que reciba una temperatura
         * en grados Celsius (double celsius) y retorne la equivalencia en Fahrenheit
         * utilizando la fórmula:
         * Fahrenheit = (celsius x 1.8) + 32
         */

        /*
         * System.out.print("Ingrese los grados °C que quiere convertir: ");
         * double grados = dato.nextDouble();
         * 
         * System.out.println(grados + "°C = " + celsiusAFahrenheit(grados) + "°F");
         */

        /*
         * Ejercicio 4: Promedio de un Arreglo
         * 
         * Crea un método estático llamado `calcularPromedio` que reciba un arreglo de
         * enteros (`int[] numeros`) y retorne el promedio de sus elementos como un
         * valor de tipo `double`.
         */

        /*
         * System.out.print("ingresa el tamaño del arreglo: ");
         * int tamanio = dato.nextInt();
         * 
         * int[] numeros = new int[tamanio];
         * 
         * for (int i = 0; i < numeros.length; i++) {
         * numeros[i] = i + 1;
         * }
         * 
         * System.out.println("El promedio es: " + calcularPromedio(numeros));
         */

        /*
         * Ejercicio 5: Buscador del Valor Máximo
         * 
         * Crea un método estático llamado `obtenerMayor` que reciba un arreglo de
         * enteros (`int[] numeros`) y retorne el número más grande del arreglo.
         */

        /*
         * System.out.print("ingresa el tamaño del arreglo: ");
         * int tamanio = dato.nextInt();
         * 
         * int[] numeros = new int[tamanio];
         * 
         * for (int i = 0; i < numeros.length; i++) {
         * System.out.print("Ingresa el número " + (i + 1) + " de " + tamanio + ": ");
         * int num = dato.nextInt();
         * 
         * numeros[i] = num;
         * }
         * 
         * System.out.println("El número mas alto del arreglo numeros es: " +
         * obtenerMayor(numeros));
         */

        /*
         * Ejercicio 6: Contador de Caracteres en Texto
         * 
         * Crea un método estático llamado `contarLetra` que reciba una cadena (`String
         * texto`) y un carácter (`char letra`), y retorne un `int` con la cantidad de
         * veces que dicho carácter aparece en el texto.
         */

        /*
         * System.out.println("Ingrese cualquier texto: ");
         * String texto = dato.nextLine();
         * String textoMinus = texto.toLowerCase();
         * 
         * System.out.print("Ingrese la letra que quiere contar: ");
         * char letra = dato.nextLine().toLowerCase().charAt(0);
         * 
         * System.out.println("La frase o texto es:\n" + texto +
         * "\nEl caracter seleccionado es: " + letra
         * + "\nSe encuentra en el texto un total de: " + contarLetra(textoMinus,
         * letra));
         */

        /*
         * Ejercicio 7: Generador de Email
         * 
         * Crea un método estático llamado `generarEmail` que reciba tres cadenas
         * (`String nombre`, `String apellido`, `String dominio`) y retorne un correo en
         * minúsculas con el formato: `"nombre.apellido@dominio"` *(Ejemplo:*
         * *"juan.perez@miempresa.com"* *)*.
         */

        /*
         * System.out.print("Ingresa tu primer nombre: ");
         * String nombre = dato.nextLine();
         * System.out.print("Ingresa tu primer apellido: ");
         * String apellido = dato.nextLine();
         * String dominio = "@miempresa.com.co";
         * 
         * System.out
         * .print("El correo de " + nombre + " " + apellido + " es:\n" +
         * generarEmail(nombre, apellido, dominio));
         */

        /*
         * Ejercicio 8: Tabla de Multiplicar (`void`)
         * 
         * Crea un método estático de tipo `void` llamado `imprimirTabla` que reciba dos
         * enteros (`int numero`, `int limite`). Debe imprimir en consola la tabla de
         * multiplicar de `numero` desde 1 hasta `limite`. *(Ejemplo si* *numero = 5*
         * *y* *limite = 3* *: imprime* *5 x 1 = 5* *,* *5 x 2 = 10* *,* *5 x 3 = 15*
         * *)*.
         */

        /*
         * System.out.print("Ingrese la tabla que quiere saber: ");
         * int num = dato.nextInt();
         * System.out.print("Ingrese el límite maximo de la tabla: ");
         * int lim = dato.nextInt();
         * 
         * imprimirTabla(num, lim);
         */

        /*
         * Ejercicio 9: Sobrecarga de Métodos I (Saludar)
         * 
         * Crea dos métodos sobrecargados con el nombre `saludar`:
         * 
         * 1. `saludar(String nombre)`: Imprime `"¡Hola, [nombre]!"`.
         * 2. `saludar(String nombre, String titulo)`: Imprime
         * `"¡Hola, [titulo] [nombre]!"` *(Ejemplo:* *"¡Hola, Dra. Ana!"* *)*.
         */

        /*
         * System.out.print("Ingresa el nombre de la persona: ");
         * String nom = dato.nextLine();
         * System.out.print("Ingresa el título de la persona: ");
         * String titulo = dato.nextLine();
         * 
         * saludar(nom, titulo);
         * saludar(nom);
         */

        /*
         * Ejercicio 10: Sobrecarga de Métodos II (Suma Flexible)
         * 
         * Crea tres métodos sobrecargados con el nombre `sumar`:
         * 
         * 1. `sumar(int a, int b)`: Retorna la suma de 2 enteros.
         * 2. `sumar(int a, int b, int c)`: Retorna la suma de 3 enteros.
         * 3. `sumar(double a, double b)`: Retorna la suma de 2 números decimales
         * (`double`).
         */

        /*
         * System.out.println("Ingrese un número número: ");
         * int num1 = dato.nextInt();
         * System.out.println("Ingrese otro número: ");
         * int num2 = dato.nextInt();
         * System.out.println("Ingrese otro número: ");
         * int num3 = dato.nextInt();
         * 
         * System.out.println("Ingrese otro número: ");
         * int num4 = dato.nextInt();
         * System.out.println("Ingrese otro número: ");
         * int num5 = dato.nextInt();
         * 
         * System.out.println("Ingrese otro número: ");
         * double num6 = dato.nextDouble();
         * System.out.println("Ingrese otro número: ");
         * double num7 = dato.nextDouble();
         * 
         * System.out.println(sumar(num1, num2, num3));
         * System.out.println(sumar(num4, num5));
         * System.out.println(sumar(num6, num7));
         */

    }

    static double calcularAreaRectangulo(double base, double altura) {

        return Math.round((base * altura) * 100.0) / 100.0;
    }

    static boolean esPar(int numero) {

        if (numero % 2 == 0) {

            return true;
        } else {

            return false;
        }
    }

    static double celsiusAFahrenheit(double grados) {

        double fahrenheit = (grados * 1.8) + 32;
        return fahrenheit;
    }

    static double calcularPromedio(int[] numeros) {

        double total = 0;
        for (int num : numeros) {
            total += num;
        }

        double promedio = total / numeros.length;

        return promedio;
    }

    static int obtenerMayor(int[] numeros) {

        int comodin = numeros[0];
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] > comodin) {
                comodin = numeros[i];
            }
        }

        return comodin;
    }

    static int contarLetra(String texto, char letra) {

        int acumulador = 0;
        for (int i = 0; i < texto.length(); i++) {

            if (texto.charAt(i) == letra) {
                acumulador++;
            }
        }

        return acumulador;
    }

    static String generarEmail(String nombre, String apellido, String dominio) {

        String correo = nombre + "." + apellido + dominio;
        String correoMinus = correo.toLowerCase();

        return correoMinus;

    }

    static void imprimirTabla(int numero, int limite) {

        System.out.println("Tabla de multiplicar del " + numero + ":");
        for (int i = 1; i <= limite; i++) {

            System.out.println(numero + " * " + i + " = " + (numero * i));
        }
    }

    static void saludar(String nombre) {

        System.out.println("¡Hola, " + nombre + "!");
    }

    static void saludar(String nombre, String titulo) {

        System.out.println("¡Hola, " + titulo + " " + nombre + "!");
    }

    static int sumar(int a, int b) {

        return a + b;
    }

    static int sumar(int a, int b, int c) {

        return a + b + c;
    }

    static double sumar(double a, double b) {

        return a + b;
    }
}
