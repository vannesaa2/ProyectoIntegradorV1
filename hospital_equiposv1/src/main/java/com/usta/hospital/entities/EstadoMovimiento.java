package com.usta.hospital.entities;

/**
 * Enum que representa el estado de un equipo en el sistema
 * DENTRO: El equipo está actualmente en las instalaciones del hospital
 * FUERA: El equipo ya salió del hospital
 */
public enum EstadoMovimiento {
    DENTRO("Dentro"),
    FUERA("Fuera");

    private final String descripcion;

    EstadoMovimiento(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}