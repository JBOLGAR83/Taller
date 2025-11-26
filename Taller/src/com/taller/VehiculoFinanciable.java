package com.taller;

import com.common.Financiable;

public class VehiculoFinanciable extends Vehiculo implements Financiable {
    public VehiculoFinanciable(String modelo, int kilometraje) {
        super(modelo, kilometraje);
    }

    @Override
    public void reparar() {
        System.out.println("Reparando vehículo financiable: " + modelo);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Vehículo financiable: " + modelo + " | Km: " + kilometraje);
    }

    @Override
    public void financiar(double cantidad, int meses) {
        System.out.println("Financiando vehículo " + modelo + " por " + meses + " meses. Monto: " + cantidad);
        calcularCuota(cantidad, meses);
    }
}