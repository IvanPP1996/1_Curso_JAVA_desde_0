public class Metodos_3 {
    public static void main(String[] args) {

        // 1) Introducción a parámetros

        /*
         * miMetodo();
         * otroMetodo();
         */

        // 2) Párametros y argumentos

        /*
         * masmetodos("Nicolas", 23);
         * masmetodos("Chanchito feliz", 12);
         */

        // 3) Valor de retorno

        /*
         * int resultado = suma(12, 25);
         * System.out.println(resultado);
         */

        // 4) Overloading

        /*
         * int res = multiplicar(2, 2, 2);
         * System.out.println(res);
         * 
         * String texto = multiplicar();
         * System.out.println(texto);
         */

        // 5) Párametros como arrays

        /*
         * int res = suma2(new int[] { 1, 2, 3, 4, 5 });
         * System.out.println(res);
         */

        // 6) Refactorización

        /*
         * Se usa para organizar el codigo por metodos cuando este es largo y si usa
         * Scanner debe poner el tipi de Scanner y el nombre Ejemplo
         * static void  refactorizado1(Scanner dato) {System.out.println(...);}; 
         * static int  refactorizado2(Scanner datoEntero) {return ...}; 
         */
    }

    // Crear un método
    static void miMetodo() {

        System.out.println("Hola mundo");
    }

    static void otroMetodo() {

        System.out.println("Chanchito feliz");
    }

    static void masmetodos(String nombre, int edad) {

        System.out.println("Hola " + nombre + " tu edad es " + edad + " años.");
    }

    static int suma(int a, int b) {

        return a + b;
    }

    static int multiplicar(int a, int b, int c) {
        return a * b * c;
    }

    static String multiplicar() {
        return "Hola chanchitos felices";
    }

    static int suma2(int[] numeros) {
        int resultado = 0;
        for (int numero : numeros) {
            resultado += numero;
        }
        return resultado;
    }

}
