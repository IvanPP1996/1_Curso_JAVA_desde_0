package examen_Orientado_objetos;

public class Auto {

    String marca;
    String modelo;

    Auto(String mrc, String mod) {
        this.marca = mrc;
        this.modelo = mod;
    }

    public void mostrarInformacion() {

        System.out.println("Auto: " + marca + " " + modelo);
    }
}
