package examen_Orientado_objetos;

public class Ejercicio_1 {
    public static void main(String[] args) {
        /*
         * Ejercicio 1: Crear tu primera Clase y Objeto
         * 
         * 1. Crea una clase llamada `Persona`.
         * 2. Agrégale dos atributos simples:
         * `String nombre;`
         * `int edad;`
         * . En una clase principal (con su método `main`), crea (instancia) un objeto
         * de la clase `Persona`.
         * . Asigna tu nombre y edad a ese objeto e imprímelos en consola.
         */

        
        Persona clasePersona = new Persona();
        clasePersona.nombre = "David";
        clasePersona.edad = 34;
        
        System.out.println(clasePersona.nombre);
        System.out.println(clasePersona.edad);
        

        /*
         * Ejercicio 2: Añadir un Método a la Clase
         * 
         * 1. Crea una clase llamada `Auto` con dos atributos:
         * `String marca;`
         * `String modelo;`
         * 2. Dentro de la clase `Auto`, define un método de tipo `void` llamado
         * `mostrarInformacion()` que imprima en consola: `"Auto: " + marca + " " +
         * modelo`
         * 3. En el método `main`, crea un objeto `Auto`, asígnale valores a sus
         * atributos y llama a su método `mostrarInformacion()`.
         */

        
        Auto claseAuto = new Auto("Susuki", "2024");
        
        claseAuto.mostrarInformacion();
        

        /*
         * Ejercicio 3: Constructor Básico
         * 
         * 1. Crea una clase llamada `Libro` con dos atributos:
         * `String titulo;`
         * `String autor;`
         * 2. Define un **constructor** que reciba `(String titulo, String autor)` e
         * inicialice los atributos usando la palabra clave `this`.
         * 3. En el `main`, crea un objeto `Libro` pasando el título y autor
         * directamente en la creación (`new Libro(...)`), e imprime sus datos.
         */

        Libro claseLibro = new Libro("Cien años de soledad", "Gabriel García Marquez");

        System.out.println("Libro seleccionado: " + claseLibro.titulo + "\nAutor es: " + claseLibro.autor);

    }
}
