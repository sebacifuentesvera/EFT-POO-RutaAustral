package com.rutaaustral.rutaaustral.modelo;

import java.time.LocalDate;
import java.util.List;

public class Bicicleta extends Arriendo implements Asegurable {
    private int aro;
    private String tipoBicicleta;

    private static final List<Integer> AROS_VALIDOS = List.of(16, 20, 26, 29);
    private static final List<String> TIPOS_VALIDOS = List.of("urbana", "montaña", "eléctrica");

    public Bicicleta(String codigo, LocalDate fechaRetiro, int diasArriendo, String sucursal, String estado, Cliente cliente,
                     int aro, String tipoBicicleta) {
        super(codigo, fechaRetiro, diasArriendo, sucursal, estado, cliente);
        if (!codigo.startsWith("BI")) {
            throw new IllegalArgumentException("El código de una Bicicleta debe comenzar con 'BI'.");
        }
        setAro(aro);
        setTipoBicicleta(tipoBicicleta);
    }

    private double calcularCostoBase() {
        double tarifaDiaria = "eléctrica".equalsIgnoreCase(tipoBicicleta) ? 15000 : 8000;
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
        return "BICICLETA";
    }

    public int getAro() {
        return aro;
    }

    public void setAro(int aro) {
        if (!AROS_VALIDOS.contains(aro)) {
            throw new IllegalArgumentException("El aro debe ser 16, 20, 26 o 29.");
        }
        this.aro = aro;
    }

    public String getTipoBicicleta() {
        return tipoBicicleta;
    }

    public void setTipoBicicleta(String tipoBicicleta) {
        if (tipoBicicleta == null || !TIPOS_VALIDOS.contains(tipoBicicleta.toLowerCase())) {
            throw new IllegalArgumentException("El tipo debe ser urbana, montaña o eléctrica.");
        }
        this.tipoBicicleta = tipoBicicleta.toLowerCase();
    }
}
