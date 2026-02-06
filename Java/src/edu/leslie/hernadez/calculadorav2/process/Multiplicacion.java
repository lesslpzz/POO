package edu.leslie.hernadez.calculadorav2.process;

public class Multiplicacion extends Suma {
    @Override
    public double calcular(double n1, double n2) {
        double resultado = 0;
        for (int i = 0; i < Math.abs(n2); i++) {
            resultado = super.calcular(resultado, n1); // Usa la lógica de Suma
        }
        return (n2 < 0) ? -resultado : resultado;
    }
}
