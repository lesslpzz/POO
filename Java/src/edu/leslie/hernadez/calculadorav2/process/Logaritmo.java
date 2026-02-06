package edu.leslie.hernadez.calculadorav2.process;

public class Logaritmo extends Potencia {
    @Override
    public double calcular(double n1, double base) {
        double exponente = 0;
        while (super.calcular(base, exponente) < n1) {
            exponente += 0.01;
        }
        return exponente;
    }
}