package edu.leslie.hernadez.calculadorav2.process;

public class Modulo extends Division {
    @Override
    public double calcular(double n1, double n2) {
        double residuo = Math.abs(n1);
        double divisor = Math.abs(n2);
        while (residuo >= divisor) {
            // Instanciamos Resta directamente para obtener el residuo paso a paso
            residuo = new Resta().calcular(residuo, divisor);
        }
        return residuo;
    }
}