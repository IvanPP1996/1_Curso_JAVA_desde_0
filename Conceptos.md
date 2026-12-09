# Conceptos de JAVA
Este curso tiene la finalidad de explicar que es JAVA desde su inicio para cualquier persona que quiera aprender a programar desde 0

## Introducción
1. **Que es Java:**<br>
Java es unlenguejae que inicio en 1991 y se puso en funcionamiento en 1995 y para el publico se lanzo en 1996.<br>
    - Es un lenguaje multiplataforma
    - Orientado a objetos
    - Esta en mas de 56 mil millones de programas

1. **Funcionamiento del código JAVA hacia la pc**<br>
Código en JAVA --> Compilador de JAVA --> JAVA byte code --> JVM<br><br>
J --> Java<br>
V --> Virtual<br>
M --> Machine<br><br>
Para instalar la JVM se necesita la JRE que es el que maneja configuraciones y librerias para que pueda funcionar el JVM y esta JRE se pone para cada sistema operativo<br><br>
J --> Java<br>
R --> Run<br>
E --> Environment<br><br>
Para obtener el JRE se necesita el JDK el cual incluye el compilador y el JRE<br><br>
J --> Java<br>
D --> Development<br>
K --> Kit

1. **Orientación de objetos**<br>
    - clase
    - Objetos: Instancia de la clase<br>
    Ejemplo 1:<br>
    Diseño de un control PS5 (clase) - La construcción de ese control (objeto)<br><br>
    Los objetos tienen **propiedades** que son caracteristicas de ese objeto como color, ancho, botones, etc. Tambien poseen **métodos** que son acciones que realizamos como saltar, correr, evitar, etc.<br><br>
    <u>**NOTA: Las clases tienen su propios métodos y los objetos manejan sus propios métodos**</u>

1. **Formas de escribir**
    - PascalCase = ControlPlayStation (clases)
    - camelCase = controlPlayStation (instancias de los objetos)

1. **Métodos**
    - Métodos de clase: Son exclusivos de la clase y se inician con "static"
    - Métodos de objetos: Son de los objetos y no se inician con ninguna palabra.

1. **Herramientas descargar**
    - IDE (Integrated Development Enviorenment) Entorno de desarrollo:<br>
    Intellij, VSCode, Eclipse, Etc...
    - JDK Se descarga desde la página de oracle en "Java (JDK) for developers" seleccionas el instalador "x64 Installer o x64 MSI Installer".

1. **Extensiones que necesitas instalar si usas VSCode**<br>
    - Language Support for Java(TM) by Red Hat
    - Code Runner
    - Extension Pack for Java
    - Maven for Java
    - Project Manager for Java

1. **Como inicar o crear un programa en VSCode**<br>
    1. Oprimes click en la barra superior del centro y pones ">" y selecciones o escribes "Java: Crear proyecto java o Java: Create Java Project".
    ![alt text](imagenes/image.png)
    1. Selecciones la carpeta donde lo vallas a guardar de tu pc.
    1. Por ultimo le pones el nombre que quieres que tenga tu proyecto.
    ![alt text](imagenes/image-1.png)
    1. Selecciones la carpeta "src --> App.java" hay es donde empezaras a correr tu código.
    ![alt text](imagenes/image-2.png)

1. **Formas de iniciar el programa**
    - Puede correrse desde la salida oprimiendo el run code.
    ![alt text](imagenes/image-3.png)
    ![alt text](imagenes/image-5.png)
    - Puede correse desde la terminal abrinedola y selecciona "Terminal" e ingresa a la carpeta src y le pones el siguiente texto para crear la clase "javac nombreArchivo.java" luego "java nombreArchivo.java" para correr el programa.
    ![alt text](imagenes/image-4.png)

1. **Compilar o poner la carpeta .class en bin para crear mas archivos .java por separado**
    - Desde la terminal te ubicas en la carpeta principal donde tienes tu proyecto
    y pones el siguiente codigo "javac -d bin src/nombreArchivo.java"
    ![alt text](imagenes/image-6.png)
    - Ahora pones esta ínea de codigo "java -cp bin NombreArchivo"
    ![alt text](imagenes/image-7.png)