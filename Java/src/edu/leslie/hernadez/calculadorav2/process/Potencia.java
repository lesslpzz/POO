package edu.leslie.hernadez.calculadorav2.process;

public class Potencia extends Multiplicacion {
    @Override
    public double calcular(double base, double exponente) {
        if (exponente == 0) return 1;
        double resultado = base;
        for (int i = 1; i < Math.abs(exponente); i++) {
            resultado = super.calcular(resultado, base); // Usa la lógica de Multiplicación
        }
        return (exponente < 0) ? (1.0 / resultado) : resultado;
    }
}
