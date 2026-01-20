package edu.leslie.hernadez.actividad1.data;

public class Auto {
    public String marca;
    public String modelo;
    public double precio;

    public Auto(String marca, String modelo, double precio) {
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
    }

    @Override
    public String toString() {
        return marca + " " + modelo + " - $" + precio;
    }
}
