package com.rutaaustral.rutaaustral.modelo;

import java.time.LocalDate;
import java.util.List;

public abstract class Arriendo {
    private String codigo;
    private LocalDate fechaRetiro;
    private int diasArriendo;
    private String sucursal;
    private String estado;
    private Cliente cliente;

    private static final List<String> SUCURSALES_VALIDAS = List.of("Puerto Varas", "Pucón", "Coyhaique");
    private static final List<String> ESTADOS_VALIDOS = List.of("Reservado", "Entregado", "Devuelto", "Revisado");

    public Arriendo(String codigo, LocalDate fechaRetiro, int diasArriendo, String sucursal, String estado, Cliente cliente) {
        setCodigo(codigo);
        setFechaRetiro(fechaRetiro);
        setDiasArriendo(diasArriendo);
        setSucursal(sucursal);
        setEstado(estado);
        setCliente(cliente);
    }

    public abstract double calcularCostoTotal();
    public abstract String getTipoEquipo();

    public void actualizarEstado(String nuevoEstado) {
        setEstado(nuevoEstado);
    }

    public void actualizarEstado(String nuevoEstado, String nuevaSucursal) {
        setEstado(nuevoEstado);
        setSucursal(nuevaSucursal);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || !codigo.matches("^(CA|KY|BI)\\d{4}$")) {
            throw new IllegalArgumentException("El código debe iniciar con CA, KY o BI seguido de 4 dígitos (Ej: CA0012).");
        }
        this.codigo = codigo;
    }

    public LocalDate getFechaRetiro() {
        return fechaRetiro;
    }

    public void setFechaRetiro(LocalDate fechaRetiro) {
        if (fechaRetiro == null) {
            throw new IllegalArgumentException("La fecha de retiro es obligatoria.");
        }
        this.fechaRetiro = fechaRetiro;
    }

    public int getDiasArriendo() {
        return diasArriendo;
    }

    public void setDiasArriendo(int diasArriendo) {
        if (diasArriendo < 1 || diasArriendo > 30) {
            throw new IllegalArgumentException("Los días de arriendo deben estar entre 1 y 30.");
        }
        this.diasArriendo = diasArriendo;
    }

    public String getSucursal() {
        return sucursal;
    }

    public void setSucursal(String sucursal) {
        if (sucursal == null || !SUCURSALES_VALIDAS.contains(sucursal)) {
            throw new IllegalArgumentException("Sucursal inválida. Debe ser Puerto Varas, Pucón o Coyhaique.");
        }
        this.sucursal = sucursal;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null || !ESTADOS_VALIDOS.contains(estado)) {
            throw new IllegalArgumentException("Estado inválido.");
        }
        this.estado = estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Todo arriendo debe tener un cliente asociado.");
        }
        this.cliente = cliente;
    }
}
