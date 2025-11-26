package com.taller;

import com.common.Reparable;

public abstract class Vehiculo implements Reparable {
    protected String modelo;
    protected int kilometraje;

    public Vehiculo(String modelo, int kilometraje) {
        this.modelo = modelo;
        this.kilometraje = kilometraje;
    }

    public String getModelo() { return modelo; }
    public int getKilometraje() { return kilometraje; }

    public abstract void mostrarInfo();
}