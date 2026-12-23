package ejercicios_refuerzo_POO_java;

public class Circulo {

    double radio;

    Circulo (double r) {

        this.radio = r;
    }

    public double calcularArea() {

        double area = Math.PI * (Math.pow(radio, 2));
        Math.round(area);
        
        return area;
    }

    public double calcularPerimetro() {

        double perimetro = 2 * Math.PI * radio;
        return perimetro;
    }
}
