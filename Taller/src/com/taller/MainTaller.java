package com.taller;

import com.common.Financiable;
import com.common.Reparable;
import java.util.*;

public class MainTaller {
    public static void main(String[] args) {
        List<Reparable> reparables = new ArrayList<>();
        reparables.add(new Moto("Yamaha MT-07", 15000));
        reparables.add(new Coche("Toyota Corolla", 120000));
        reparables.add(new VehiculoFinanciable("BMW Serie 5", 50000));

        System.out.println("=== Reparaciones ===");
        for (Reparable r : reparables) {
            r.diagnosticar();
            r.reparar();
        }

        Iterator<Reparable> it = reparables.iterator();
        while (it.hasNext()) {
            Reparable r = it.next();
            if (r instanceof Vehiculo && ((Vehiculo) r).getKilometraje() > 100000) {
                System.out.println("Eliminando por alto kilometraje: " + ((Vehiculo) r).getModelo());
                it.remove();
            }
        }

        System.out.println("\n=== Lista después de eliminar ===");
        reparables.forEach(Reparable::reparar);

        Reparable reparacionEspecial = new Reparable() {
            @Override
            public void reparar() {
                System.out.println("Reparación especial: cambio completo de motor.");
            }
        };
        reparacionEspecial.reparar();

        List<Financiable> financiables = new ArrayList<>();
        financiables.add(new VehiculoFinanciable("Audi A6", 30000));

        Financiable financiacionEspecial = new Financiable() {
            @Override
            public void financiar(double monto, int meses) {
                double descuento = monto * 0.9;
                System.out.println("Financiación especial con descuento: " + descuento + " € en " + meses + " meses.");
                calcularCuota(descuento, meses);
            }
        };

        System.out.println("\n=== Financiaciones ===");
        financiables.forEach(f -> f.financiar(25000, 36));
        financiacionEspecial.financiar(20000, 24);
    }
}