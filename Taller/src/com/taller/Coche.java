package com.taller;

public class Coche extends Vehiculo {
    public Coche(String modelo, int kilometraje) {
        super(modelo, kilometraje);
    }

    @Override
    public void reparar() {
        System.out.println("Reparando coche: " + modelo);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Coche: " + modelo + " | Km: " + kilometraje);
    }
}