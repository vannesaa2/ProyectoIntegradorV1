package com.usta.hospital.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.io.Serializable;

/**
 * Entidad que representa los roles del sistema
 * Roles disponibles:
 * - ADMIN: Acceso completo al sistema (CRUD de todas las entidades)
 * - SEGURIDAD: Puede registrar entradas/salidas y consultar
 * - BIOMEDICO: Puede ver lista de equipos dentro y revisar fichas técnicas
 */
@Data
@Entity
@Table(name = "ROLES")
public class RolEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rol")
    private Long idRol;

    @NotNull(message = "El nombre del rol es obligatorio")
    @Size(min = 1, max = 40, message = "El nombre del rol debe tener entre 1 y 40 caracteres")
    @Column(name = "nombre_rol", length = 40, nullable = false, unique = true)
    private String nombreRol;

    // Constructores
    public RolEntity() {
    }

    public RolEntity(String nombreRol) {
        this.nombreRol = nombreRol;
    }
}