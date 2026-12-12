
//Librerías para usar y ver arreglos
import java.lang.reflect.Array;
import java.util.Arrays;

public class ejercicios_tipos_basicos_1 {
    public static void main(String[] args) {

        // Ejercicio 1

        String mensaje = "      Aprender Java es genial!        ";

        String mensajeSinEspacios = mensaje.trim();
        String mensajeMayusculas = mensajeSinEspacios.toUpperCase();
        String remplazopalabra = mensajeMayusculas.replace("GENIAL", "INCREÍBLE");
        int largoMensaje = remplazopalabra.length();
        System.out.println(largoMensaje);

        // Ejercicio 2

        int[] numeros = { 10, 20, 30, 40, 50 };

        numeros[2] = 35;

        System.out.println(numeros[0]);
        System.out.println(numeros[numeros.length - 1]);
        System.out.println(numeros.length);

        // Ejercicio 3

        final double PI = 3.14159;

        int PiEntero = (int) PI;

        System.out.println(PI);
        System.out.println(PiEntero);

        // ejercicio 4

        /* public class EjercicioTipos { 
            public static void main(String[] args) { 
                double IVA = 0.19; 
                IVA = 0.21; 
                String[] frutas = new String[3]; 
                frutas[0] = "Pera";
                frutas[1] = "Manzana";
                System.out.println("Primera fruta: " + frutas[0].toUpperCase()); 
            } 
        } */

    }
}
