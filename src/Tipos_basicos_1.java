
// // Librería para formato de números
// import java.text.NumberFormat;
// // Librería para arreglos mostrar
// import java.util.Arrays;
// // Librería para usar Locale
// import java.util.Locale;
// // Librería para Scanner solicitar datos
// import java.util.Scanner;
// // Librería para usar Point
// import java.awt.*;
// import javax.swing.text.Position;

public class Tipos_basicos_1 {
    public static void main(String[] args) {

        // 1) Variables y tipos de datos
        /*
         * byte edad = 18;
         * long numeroLong = 15;
         * int numeroGrande = 1000;
         * 
         * float numeroFloat = 13.5f;
         * double numeroDecimal = 15.5;
         * 
         * boolean isActive = true;
         * boolean isNotActive = false;
         * 
         * char curso = 'A';
         * 
         * System.out.println(edad);
         * System.out.println(numeroGrande);
         * System.out.println(numeroLong);
         * System.out.println(numeroFloat);
         * System.out.println(numeroDecimal);
         * System.out.println(isActive);
         * System.out.println(isNotActive);
         * System.out.println(curso);
         */

        // 2) Strings

        /*
         * String texto = "Hola mundo!";
         * String malo = "      Chanchito feliz         ";
         * 
         * // Metódos
         * int largoTexto = texto.length();
         * String remplazoTexto = texto.replace("Hola", "Chao");
         * String eliminarEspaciosMalo = malo.trim();
         * 
         * System.out.println(texto);
         * System.out.println(largoTexto);
         * System.out.println(remplazoTexto);
         * System.out.println(texto.endsWith("undo!"));
         * System.out.println(texto.startsWith("Ch"));
         * System.out.println(texto.contains(" mu"));
         * System.out.println(texto.indexOf("mun"));
         * System.out.println(texto.toUpperCase());
         * System.out.println(texto.toLowerCase());
         * System.out.println(malo);
         * System.out.println(eliminarEspaciosMalo);
         */

        // 3) Caracteres de escape

        /*
         * String texto = "C:\\Hola \"mundo!\">";
         * String textoSaltoLinea = "Hola \nmundo!";
         * String textotabulacion = "Hola \tmundo!";
         * 
         * System.out.println(texto);
         * System.out.println(textoSaltoLinea);
         * System.out.println(textotabulacion);
         */

        // 4) Arrays

        /*
         * int[] numeros = { 0, 1, 2, 3, 4 };
         * numeros[0] = 5;
         * numeros[3] = 7;
         * 
         * System.out.println(Arrays.toString(numeros));
         * System.out.println(numeros.length);
         * 
         * Arrays.sort(numeros);
         * System.out.println(Arrays.toString(numeros));
         */

        // 5) Arrays de multiples dimensiones

        /*
         * int[][] numeros = { { 0, 1 }, { 2, 3 } };
         * int[][] numeros2 = new int[3][2];
         * int[][][] numeros3 = new int[3][2][4];
         * numeros2[0][0] = 6;
         * numeros3[0][0][0] = 8;
         * 
         * System.out.println(Arrays.deepToString(numeros));
         * System.out.println(Arrays.deepToString(numeros2));
         * System.out.println(Arrays.deepToString(numeros3));
         */

        // 6) Constantes

        /*
         * final String empresa = "Chanchito feliz I&C";
         * System.out.println(empresa);
         */

        // 6) Operadores aritmeticos

        /*
         * int a = 2 + 2;
         * int b = 2 - 2;
         * int c = 2 * 2;
         * int d = 10 / 3;
         * int e = 4 % 3;
         * float f = 10f / 3f;
         * double g = 10.0 / 3.0;
         * 
         * int x = 5;
         * int y = x++;
         * x += 5;
         * 
         * System.out.println(a);
         * System.out.println(b);
         * System.out.println(c);
         * System.out.println(d);
         * System.out.println(e);
         * System.out.println(f);
         * System.out.println(g);
         * System.out.println(x);
         * System.out.println(y);
         */

        // 7) Orden de las operaciones

        /*
         * int r = (5 + 3) * 2;
         * System.out.println(r);
         */

        // 8) Conversión de tipos
        // Conversión implicita: byte -> short -> int -> long -> float -> double

        /*
         * byte a = 1;
         * int b = 15;
         * double d = 15.15;
         * 
         * int c = a + b;
         * double e = b + d;
         * 
         * System.out.println(c);
         * System.out.println(e);
         * 
         * // conversión explícita:
         * int x = 15;
         * double y = 15.015;
         * int z = (int) (x + y);
         * int w = x + (int) y;
         * 
         * System.out.println(z);
         * System.out.println(w);
         * 
         * String j = "1.1";
         * int k = 5;
         * 
         * double l = Double.parseDouble(j) + k;
         * 
         * System.out.println(l);
         */

        // 9) Clase math

        /*
         * System.out.println(Math.abs(-15));
         * System.out.println(Math.ceil(10.000001));
         * System.out.println(Math.floor(10.99999));
         * System.out.println(Math.max(15, 25));
         * System.out.println(Math.min(15, 25));
         * System.out.println(Math.round(15.5));
         * System.out.println(Math.random());
         * System.out.println(Math.random() * 100);
         * System.out.println((int) (Math.random() * 100));
         */

        // 10) Formato de números

        /*
         * NumberFormat numeroFormato = NumberFormat.getCurrencyInstance();
         * String result = numeroFormato.format(1099.90); // Convirtiendo a dinero
         * 
         * Locale localColombia = Locale.forLanguageTag("es-CO");
         * NumberFormat formatoColombia =
         * NumberFormat.getCurrencyInstance(localColombia);
         * String monedaColombia = formatoColombia.format(30000);
         * 
         * System.out.println(result);
         * System.out.println(monedaColombia);
         * 
         * NumberFormat porcentaje = NumberFormat.getPercentInstance();
         * System.out.println(porcentaje.format(0.15));
         */

        // 11) Clase Scanner

        /*
         * Scanner escaner = new Scanner(System.in);
         * 
         * String valor = escaner.nextLine();
         * System.out.println(valor);
         * 
         * System.out.print("Ingresa tu edad: ");
         * byte valorNumeroByte = escaner.nextByte();
         * System.out.print("Tu edad es: " + valorNumeroByte);
         */

        // 12) Referencia vs primitivo

        // Primitivas
        /* int a = 15;
        int b = a;
        b = 33;
        System.out.println(a);

        String z = "Hola mundo";
        String x = z;
        String y = z.toUpperCase();
        System.out.println(y);

        // Referencia
        Point punto1 = new Point();
        Point punto2 = punto1;
        punto2.x = 15;
        System.out.println(punto1); */

        // 13) var

        /* var x = 45;
        var y = "Hola"; */

    }
}
