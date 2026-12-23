package ejercicios_refuerzo_POO_java;

public class Personaje {

    String nombre;
    int vida;

    Personaje(String name, int life) {

        this.nombre = name;
        this.vida = life;
    }

    public int generarAtaqueAleatorio() {

        int danioAleatorio = (int) (Math.random() * 20 + 1);
        return danioAleatorio;
    }

    public void recibirDaño(int danio) {

        this.vida = Math.max(0, this.vida - danio);
        System.out.println(nombre + " recibió " + danio + " de daño. Vida restante: " + this.vida);
    }

    public boolean estaVivo() {

        return this.vida > 0;
    }
}
