package com.rutaaustral.rutaaustral.modelo;

import java.time.LocalDate;

public class Carpa extends Arriendo {
    private int capacidadPersonas;
    private String temporada;

    public Carpa(String codigo, LocalDate fechaRetiro, int diasArriendo, String sucursal, String estado, Cliente cliente,
                 int capacidadPersonas, String temporada) {
        super(codigo, fechaRetiro, diasArriendo, sucursal, estado, cliente);
        if (!codigo.startsWith("CA")) {
            throw new IllegalArgumentException("El código de una Carpa debe comenzar con 'CA'.");
        }
        setCapacidadPersonas(capacidadPersonas);
        setTemporada(temporada);
    }

    @Override
    public double calcularCostoTotal() {
        double tarifaDiaria = 5000;
        if ("cuatro estaciones".equalsIgnoreCase(temporada)) {
            tarifaDiaria += 2000;
        }
        return tarifaDiaria * getDiasArriendo();
    }

    @Override
    public String getTipoEquipo() {
        return "CARPA";
    }

    public int getCapacidadPersonas() {
        return capacidadPersonas;
    }

    public void setCapacidadPersonas(int capacidadPersonas) {
        if (capacidadPersonas < 1 || capacidadPersonas > 8) {
            throw new IllegalArgumentException("La capacidad de la carpa debe ser entre 1 y 8 personas.");
        }
        this.capacidadPersonas = capacidadPersonas;
    }

    public String getTemporada() {
        return temporada;
    }

    public void setTemporada(String temporada) {
        if (temporada == null || (!temporada.equalsIgnoreCase("tres estaciones") && !temporada.equalsIgnoreCase("cuatro estaciones"))) {
            throw new IllegalArgumentException("La temporada debe ser 'tres estaciones' o 'cuatro estaciones'.");
        }
        this.temporada = temporada.toLowerCase();
    }
}
