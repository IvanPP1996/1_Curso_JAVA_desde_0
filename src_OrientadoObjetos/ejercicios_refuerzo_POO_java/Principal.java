package ejercicios_refuerzo_POO_java;

// Libreria para pedir datos desde terminal
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        /*
         * Ejercicio 1: Clase `Circulo` (Geometría y Redondeo)
         * 
         * Crea una clase llamada `Circulo` que represente una figura geométrica y
         * aplique cálculos matemáticos.
         ** 
         * Requisitos:**
         * 
         * 1. **Atributos:** `double radio;`
         * 2. **Constructor:** Recibe e inicializa el `radio` usando la palabra clave
         * `this`.
         * 3. **Métodos:**
         * `calcularArea()`: Retorna el área usando `Math.PI` y `Math.pow(radio, 2)`.
         * `calcularPerimetro()`: Retorna el perímetro usando `2 * Math.PI * radio`.
         * `evaluarTamaño()`:
         * Si el área es mayor o igual a `50.0`, imprime: `"Círculo grande (Área: " +
         * areaRedondeada + ")"`.
         * Si el área es menor a `50.0`, imprime: `"Círculo pequeño (Área: " +
         * areaRedondeada + ")"`.
         * *Pista:* Puedes redondear el área usando `Math.round(area)`.
         */

        Scanner dato = new Scanner(System.in);

        System.out.println("++++++++++++++++++++++++++++++++++++++++");
        System.out.println("+++++++Dimensiones de un circulo++++++++");
        System.out.println("++++++++++++++++++++++++++++++++++++++++");

        System.out.println("\nIngrese la opción que quiere saber:\n1 - Área.\n2 - Perimetro.: ");
        int opcion = dato.nextInt();

        System.out.print("Ingrese el radio: ");
        double radioIngresado = dato.nextDouble();
        Circulo claseCirculo = new Circulo(radioIngresado);

        switch (opcion) {
            case 1:
                if (claseCirculo.calcularArea() >= 50.0) {
                    System.out.println(
                            "Círculo grande (Área: " + Math.round(claseCirculo.calcularArea() * 100.0) / 100.0 + ")");
                } else {
                    System.out.println(
                            "Círculo pequeño (Área: " + Math.round(claseCirculo.calcularArea() * 100.0) / 100.0 + ")");
                }
                break;

            case 2:
                System.out.println(
                        "El perimetro del ciruclo es: " + Math.round(claseCirculo.calcularPerimetro() * 100.0) / 100.0);
                break;
            default:
                System.out.println("¡¡¡ERROR!!! Intenta de nuevo");
                break;
        }

        /*
         * Ejercicio 2: Clase `Personaje` (Combate, Azar y Control de Vida)
         * 
         * Simula un personaje de un videojuego que puede recibir daño y calcular
         * ataques aleatorios.
         ** 
         * Requisitos:**
         * 
         * 1. **Atributos:** `String nombre;` e `int vida;`
         * 2. **Constructor:** Recibe e inicializa ambos atributos con `this`.
         * 3. **Métodos:**
         * `generarAtaqueAleatorio()`: Genera e imprime un valor de daño aleatorio entre
         * **1 y 20** usando `Math.random()`. *(Fórmula:* *(int)(Math.random() * 20) +
         * 1* *)*.
         * `recibirDaño(int daño)`:
         * Resta el daño recibido a la `vida`.
         * Usa `Math.max(0, vida)` para asegurarte de que la vida **nunca quede en
         * números negativos** (mínimo 0).
         * Muestra un mensaje con la vida restante.
         * `estaVivo()`: Retorna `true` si la `vida >= 0`, o `false` si la `vida ==
         * 0`.
         */

        System.out.println("++++++++++++++++++++++++++++++++++++++++");
        System.out.println("+++++++Daño personaje aleatorio+++++++++");
        System.out.println("++++++++++++++++++++++++++++++++++++++++");

        System.out.print("Ingrese el nombre del personaje: ");
        dato.nextLine();
        String nombre = dato.nextLine();
        System.out.print("\nIngrese la vida del personaje: ");
        int vida = dato.nextInt();

        Personaje clasePersonaje = new Personaje(nombre, vida);

        int danioCalculado = clasePersonaje.generarAtaqueAleatorio();
        clasePersonaje.recibirDaño(danioCalculado);
        if (clasePersonaje.estaVivo()) { 
            System.out.println("¡Sigue luchando!"); } 
        else { 
            System.out.println("GAME OVER: El personaje ha caído."); }

        /*
         * Ejercicio 3: Clase `SimuladorInversion` (Interés Compuesto y Riesgo)
         * 
         * Crea un simulador financiero que calcule el rendimiento de una inversión a
         * varios años.
         *
         * Requisitos:
         * 
         * * **Atributos:** `double capitalInicial;`, `double tasaInteres;` (ejemplo
         * `0.05` para 5%), `int años;`
         * **Constructor:** Recibe e inicializa los 3 atributos.
         * **Métodos:**
         * `calcularMontoFinal()`: Calcula y retorna el monto final usando la fórmula
         * de interés compuesto:
         * Monto Final = capitalInicial * Math.pow(1 + tasaInteres, años)
         * `analizarRendimiento()`:
         * Obtiene la ganancia neta (`montoFinal - capitalInicial`).
         * Si la ganancia neta es mayor a `1000`, imprime:
         * `"Inversión de Alto Rendimiento"`.
         * Si la ganancia neta está entre `500` y `1000`, imprime:
         * `"Inversión de Rendimiento Moderado"`.
         * Si es menor a `500`, imprime: `"Inversión de Bajo Rendimiento"`.
         */

        System.out.println("**********************************************");
        System.out.println("************Simulador de inversión************");
        System.out.println("**********************************************\n");

        System.out.println(
                "Programa para calcular inversiones por simulación.\nSelecciona una opción:\n1 - Iniciar simulación.\n2 -Salir del programa");
        int eleccion = dato.nextInt();

        while (eleccion != 2) {
            System.out.print("Ingresa el monto inicial: ");
            dato.nextLine();
            double monto_Inicial = dato.nextDouble();
            System.out.print("Ingresa la tasa de interes de este año: ");
            dato.nextLine();
            double tasa_Interes = dato.nextDouble();
            System.out.print("Ingrese el año: ");
            int anio_ = dato.nextInt();

            Finanza claseFinanza = new Finanza(monto_Inicial, tasa_Interes, anio_);

            System.out.println(claseFinanza.analizarRendimiento());

            System.out.println(
                    "Si quieres seguir slecciona una de estas opciones:\n1 - Iniciar simulación.\n2 -Salir del programa");
            eleccion = dato.nextInt();
        }

        System.out.println("Programa finalizado.\nGracias vuelve pronto");

        dato.close();
    }
}
