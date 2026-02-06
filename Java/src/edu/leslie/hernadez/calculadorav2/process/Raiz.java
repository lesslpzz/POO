package edu.leslie.hernadez.calculadorav2.process;

public class Raiz extends Potencia {
    @Override
    public double calcular(double n1, double n2) {
        double x = 0;
        while (super.calcular(x, n2) < n1) {
            x += 0.01;
        }
        return x;
    }
}


