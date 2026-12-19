public class Clase_orientado_objetos {

    static String tableName = "user";

    String nombre;

    double id = Math.random();

    Clase_orientado_objetos(String name) {

        this.nombre = name;
    }

    public void saludar() {

        System.out.println("\nHola mundo soy: " + this.nombre + "\nMi ID es: " + this.id);
    }
    public void saludar2() {

        System.out.println("\nHola mundo soy: " + tableName);
    }


}
