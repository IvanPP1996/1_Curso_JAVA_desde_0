# Evaluación

### Parte 1: Evaluación conceptos (Teoría)

1. El ecosistema de Java (JVM, JRE, JDK):<br>
Relaciona cada componente con su definición correspondiente.

    * **A) JVM** *(Java Virtual Machine)*
    * **B) JRE** *(Java Runtime Environment)*
    * **C) JDK** *(Java Development Kit)*

    **( 1 )** Incluye el compilador (`javac`) y las herramientas necesarias para escribir y compilar aplicaciones **(C)**

    **( 2 )** Entorno de ejecución que contiene las bibliotecas y la configuración para poder correr aplicaciones Java **(B)**

    **( 3 )** Máquina virtual que toma el **bytecode** y lo interpreta/ejecuta en cada sistema operativo específico **(A)**

2. Flujo de ejecución en Java:<br>
¿Cuál es la secuencia correcta de cómo se transforma tu código Java para poder ejecutarse en Windows, Mac o Linux?<br><br>
**Código Java ---> Compilador Java ---> Bytecode ---> JVM**

3. Convenciones y Punto de Entrada:
    * a) ¿Qué convención de nombres se utiliza para declarar una **Clase** en Java (ej. `ControlPlaystation` o `Main`)?<br><br>
    **PascalCase**

    * b) ¿Cuál es el método principal que Java busca obligatoriamente para iniciar la ejecución de un programa? <br><br>

    **static void main (String[] args)**


### Parte 2: Ejercicio Práctico de Código

Un compañero intentó escribir su primer programa en Java para mostrar dos mensajes en consola, pero al intentar compilarlo obtuvo múltiples errores:

```
// Código sin corregir

public class miPrimerPrograma { 
    public static void Main(string[] args) { 
        system.out.println("¡Bienvenido al curso de Java!")
        System.out.println('Hola Mundo'); 
    } 
}

// Código corregido

public class MiPrimerPrograma { 
    public static void main(String[] args) { 
        System.out.println("¡Bienvenido al curso de Java!");
        System.out.println("Hola Mundo"); 
    } 
}
```