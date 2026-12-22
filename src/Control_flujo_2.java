//import java.util.Scanner;

public class Control_flujo_2 {
    public static void main(String[] args) {

        // 1) Operadores de comparación

        /*
         * int a = 15;
         * int b = 10;
         * 
         * System.out.println(a == b); // False
         * System.out.println(a != b); // True
         * System.out.println(a >= b); // True
         * System.out.println(a <= b); // False
         */

        // 2) Operadores de lógicos

        /*
         * boolean a = true;
         * boolean b = false;
         * 
         * boolean c = a || b; // OR
         * boolean d = a && b; // AND
         * 
         * System.out.println(c);
         * System.out.println(d);
         * 
         * boolean x = !a; // NOT
         * 
         * System.out.println(x);
         * 
         * boolean esMAyor = true;
         * boolean esActivo = false;
         * boolean esPremium = true;
         * boolean isOn = true;
         * 
         * String cupon = "Chanchito feliz";
         * 
         * boolean promo = cupon.equals("Ultimate Java") ||
         * cupon.equals("Chanchito feliz");
         * boolean puedeComprar = esMAyor && esActivo;
         * 
         * System.out.println(promo + "\n" + puedeComprar);
         */

        // 3) IF

        /*
         * int edad = 8;
         * String movieClasificacion = "R18";
         * 
         * boolean esRestringido = movieClasificacion.contains("R");
         * 
         * if (edad >= 18 && esRestringido) {
         * System.out.println("Puedes ver la película");
         * } else {
         * System.out.println("No puedes ver la película");
         * }
         */

        // 4) Alcance

        /*
         * String mensaje = "Seco para programar";
         * 
         * if (true) {
         * mensaje = "Chanchito feliz";
         * }
         * 
         * System.out.println(mensaje);
         * System.out.println("Fin de aplicación");
         */

        // 5) Operador ternario

        /*
         * int edad = 23;
         * String mensaje = edad >= 18 ? "Puede votar" : "No puede votar";
         * 
         * System.out.println(mensaje);
         */

        // 6) Switch

        /*
         * String action = "Listar";
         * 
         * switch (action) {
         * case "Agregar":
         * System.out.println("Agregando recurso");
         * break;
         * case "eliminar":
         * System.out.println("Eliminando recurso");
         * break;
         * default:
         * System.out.println("Opción invalida");
         * break;
         * }
         */

        // 7) For

        /*
         * String[] textos = { "Hola mundo", "Chanchito feliz", "Usuario 1" };
         * 
         * for (int i = 0; i < 5; i++) {
         * System.out.println("Indice " + i);
         * }
         */

        // 8) While

        /*
         * int i = 0;
         * 
         * while (i <= 5) {
         * System.out.println("Indice " + i);
         * i++;
         * }
         */

        /*
         * Scanner escaneo = new Scanner(System.in);
         * String input = "";
         * 
         * while (!input.equals("salir")) {
         * System.out.print("\nIngresa comando: ");
         * input = escaneo.next().toLowerCase();
         * System.out.print(input);
         * }
         */

        // 9) Do While

        /*
         * int i = 2;
         * do {
         * System.out.println(i);
         * i++;
         * } while (i < 5);
         */

        // 9) BREAK y CONTINUE

        /*
         * Scanner escaneo = new Scanner(System.in);
         * String input = "";
         * 
         * while (true) {
         * System.out.println("Ingresar un comando");
         * input = escaneo.next().toLowerCase();
         * 
         * if (input.equals("salir")) {
         * System.out.println("Estas viendo break");
         * break;
         * } else if (input.equals("continuar")) {
         * System.out.println("Estas viendo continue");
         * continue;
         * }
         * }
         */

        // 10) For Each

        /*
         * String[] personajes = { "Goku", "Vegeta", "Chanchito feliz" };
         * 
         * // for (int i = 0; i < personajes.length; i++) {
         * // System.out.println(personajes[i]);
         * // }
         * 
         * for (String personaje : personajes) {
         * System.out.println(personaje);
         * }
         */
    }
}
