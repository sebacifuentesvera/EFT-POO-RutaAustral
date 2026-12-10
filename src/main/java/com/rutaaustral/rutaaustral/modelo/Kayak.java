package com.rutaaustral.rutaaustral.modelo;

import java.time.LocalDate;

public class Kayak extends Arriendo implements Asegurable {
    private double largoMetros;
    private int plazas;

    public Kayak(String codigo, LocalDate fechaRetiro, int diasArriendo, String sucursal, String estado, Cliente cliente,
                 double largoMetros, int plazas) {
        super(codigo, fechaRetiro, diasArriendo, sucursal, estado, cliente);
        if (!codigo.startsWith("KY")) {
            throw new IllegalArgumentException("El código de un Kayak debe comenzar con 'KY'.");
        }
        setLargoMetros(largoMetros);
        setPlazas(plazas);
    }

    private double calcularCostoBase() {
        double tarifaDiaria = 12000;
        if (plazas == 2) {
            tarifaDiaria += 4000;
        }
        return tarifaDiaria * getDiasArriendo();
    }

    @Override
    public double costoSeguro() {
        return calcularCostoBase() * 0.08;
    }

    @Override
    public double calcularCostoTotal() {
        return calcularCostoBase() + costoSeguro();
    }

    @Override
    public String getTipoEquipo() {
        return "KAYAK";
    }

    public double getLargoMetros() {
        return largoMetros;
    }

    public void setLargoMetros(double largoMetros) {
        if (largoMetros < 2.5 || largoMetros > 5.5) {
            throw new IllegalArgumentException("El largo del kayak debe estar entre 2,5 y 5,5 metros.");
        }
        this.largoMetros = largoMetros;
    }

    public int getPlazas() {
        return plazas;
    }

    public void setPlazas(int plazas) {
        if (plazas != 1 && plazas != 2) {
            throw new IllegalArgumentException("Las plazas del kayak deben ser 1 o 2.");
        }
        this.plazas = plazas;
    }
}
