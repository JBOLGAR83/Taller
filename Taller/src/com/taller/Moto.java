package com.taller;

public class Moto extends Vehiculo {
    public Moto(String modelo, int kilometraje) {
        super(modelo, kilometraje);
    }

    @Override
    public void reparar() {
        System.out.println("Reparando moto: " + modelo);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Moto: " + modelo + " | Km: " + kilometraje);
    }
}