package ejercicios_refuerzo_POO_java;

public class Finanza {
    
    double capitalInicial; 
    double tasaInteres;
    int anio;

    Finanza (double C_Inicial, double T_interes, int A_duracion) {

        this.capitalInicial = C_Inicial;
        this.tasaInteres = T_interes;
        this.anio = A_duracion;
    }

    public double calcularMontoFinal() {
        
        double montoFinal = capitalInicial * Math.pow(1 + tasaInteres, anio);
        
        return montoFinal;
    }

    public String analizarRendimiento() {

        double ganaciaNeta = calcularMontoFinal() - capitalInicial;

        if (ganaciaNeta >= 500 && ganaciaNeta <= 1000) {
            
            return "Inversión de Rendimiento Moderado";
        } else if (ganaciaNeta > 1000) {
            
            return "Inversión de Alto Rendimiento";
        } else if (ganaciaNeta < 500) {
            
            return "Inversión de Bajo Rendimiento";
        } else {

            return "Perdida de inversión";
        }
    }
}
