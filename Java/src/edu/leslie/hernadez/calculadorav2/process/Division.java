package edu.leslie.hernadez.calculadorav2.process;

public class Division extends Resta {
    @Override
    public double calcular(double n1, double n2) {
        if (n2 == 0) throw new ArithmeticException("No se puede dividir por cero");
        double cociente = 0;
        double residuo = Math.abs(n1);
        while (residuo >= Math.abs(n2)) {
            residuo = super.calcular(residuo, Math.abs(n2)); // Usa la lógica de Resta
            cociente++;
        }
        return (n1 < 0 ^ n2 < 0) ? -cociente : cociente;
    }
}
