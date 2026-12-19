public class Orientado_objetos {
    public static void main(String[] args) {

        // 1) Propiedades

        /*
         * Clase_orientado_objetos claseObjeto = new Clase_orientado_objetos();
         * claseObjeto.nombre = "Carlos";
         * 
         * Clase_orientado_objetos claseObjeto2 = new Clase_orientado_objetos();
         * claseObjeto2.nombre = "Jenny";
         */

        // System.out.println(claseObjeto.nombre);
        // System.out.println(claseObjeto2.nombre);

        /*
         * NOTA: CADA VEZ QUE USES CLASES AL LLAMARLAS DEBES CREARLAS O LLAMARLAS AL
         * MISMO TIEMPO
         * "javac -d .\bin\ .\src\Orientado_objetos.java .\src\Clase_orientado_objetos.java"
         */

        // 2) Valores iniciales

        /*
         * System.out.println(claseObjeto.id);
         * System.out.println(claseObjeto2.id);
         */

        // 4) Método constructor

        Clase_orientado_objetos claseObjeto = new Clase_orientado_objetos("Carlos");

        Clase_orientado_objetos claseObjeto2 = new Clase_orientado_objetos("Jenny");

        // 3) Métodos

        claseObjeto.saludar();
        claseObjeto2.saludar();

        // 5) Propiedades estáticas

        claseObjeto.saludar2();
        System.out.println(Clase_orientado_objetos.tableName);

    }
}
