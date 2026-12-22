# Evaluación

### Parte 1: Conceptos rápidos teoría

1. Clasifica cada uno de los siguientes elementos en **Primitivo** o **Referencia**:<br>
   - int (primitivo)
   - String (referencia)
   - double (primitivo)
   - int[] (Array de enteros) (referencia)
   - boolean (primitivo)

2. Inmutabilidad de los `String`: Observa el siguiente fragmento de código:

```
String texto = "Hola";
texto.concat(" Mundo");
System.out.println(texto);
```

¿Qué imprimirá en consola? ¿Por qué no imprime `"Hola Mundo"`?

No imprime `hola mundo` porque lo strings no se pueden moficar por tal motivo solo imprime `hola` si quiere concatenar tendria que crear otra varibal eaparte y luego concatenar ambas frases con `+` en el mensaje de consola.

### Parte 2: Ejercicios Prácticos de Código

1.  Manipulación de Cadenas de Texto (`String`)<br>
    Dada la siguiente variable de texto:<br>
    `String mensaje = " Aprender Java es genial! ";`<br><br>
    Escribe los pasos en Java para realizar e imprimir lo siguiente:

    - Eliminar los espacios al inicio y al final del texto.
    - Convertir todo el texto resultante a **mayúsculas**.
    - Reemplazar la palabra `"GENIAL"` por `"INCREÍBLE"`.
    - Obtener e imprimir la **longitud** (número de caracteres) del texto final.

    ```
    String mensaje = "      Aprender Java es genial!        ";

    String mensajeSinEspacios = mensaje.trim();
    String mensajeMayusculas = mensajeSinEspacios.toUpperCase();
    String remplazopalabra = mensajeMayusculas.replace("GENIAL", "INCREÍBLE");
    int largoMensaje = mensajeMayusculas.length();
    System.out.println(largoMensaje);
    ```

1.  Operaciones con Arreglos (`Arrays`)<br>
    Dado un arreglo de enteros con los valores iniciales `{10, 20, 30, 40, 50}`:
    1. Declara e inicializa el arreglo llamado `numeros`.
    2. Modifica el **tercer elemento** (índice 2) para que ahora valga `35`.
    3. Imprime en consola:
       - El **primer elemento**.
       - El **último elemento** (utilizando la propiedad `.length` para calcular su posición).
       - La **longitud total** del arreglo.

    ```
    int[] numeros = { 10, 20, 30, 40, 50 };
    numeros[2] = 35;

    System.out.println(numeros[0]);
    System.out.println(numeros[numeros.length - 1]);
    System.out.println(numeros.length);
    ```

1.  Conversión de Tipos (_Casting_) y Constantes (`final`)
    - Declara una constante de tipo `double` llamada `PI` con el valor `3.14159`.
    - Realiza un **casting explícito** para convertir `PI` a un número entero de tipo `int` y almacénalo en una variable llamada `piEntero`.
    - Imprime `PI` y `piEntero`. Explica brevemente qué ocurrió con los decimales al hacer la conversión.

    ```
    final double PI = 3.14159;

    int PiEntero = (int) PI;

    System.out.println(PI);
    System.out.println(PiEntero);
    ```
1. Detective de Código (Errores de Compilación y Ejecución)<br>
    Analiza el siguiente código que escribió un estudiante:
    ```
    public class EjercicioTipos { 
        public static void main(String[] args) { 
            final double IVA = 0.19; 
            IVA = 0.21; 
            String[] frutas = new String[3]; 
            frutas[1] = "Manzana"; 
            System.out.println("Primera fruta: " + frutas[0].toUpperCase()); 
        } 
    }
    ```
    * Identifica los **2 errores principales** en este código:
        * Uno ocurrirá al compilar (relacionado con `final`).
        * El otro ocurrirá al ejecutar el programa (relacionado con la posición `frutas[0]`).
    * Escribe la versión del código totalmente corregida para que funcione sin fallos.
    ```
    public class EjercicioTipos { 
        public static void main(String[] args) { 
            double IVA = 0.19; 
            IVA = 0.21; 
            String[] frutas = new String[3]; 
            frutas[0] = "Pera";
            frutas[1] = "Manzana";
            System.out.println("Primera fruta: " + frutas[0].toUpperCase()); 
        } 
    }
    ```
