package com.usta.hospital.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.io.Serializable;

/**
 * Entidad que representa equipos tecnológicos y biomédicos externos
 * que ingresan al Hospital San Rafael de proveedores o terceros
 */
@Data
@Entity
@Table(name = "EQUIPOS_EXTERNOS")
public class EquipoExternoEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_equipo")
    private Long idEquipo;

    @NotBlank(message = "El tipo de equipo es obligatorio")
    @Size(max = 100, message = "El tipo debe tener máximo 100 caracteres")
    @Column(name = "tipo", length = 100, nullable = false)
    private String tipo;

    @NotBlank(message = "La marca es obligatoria")
    @Size(max = 100, message = "La marca debe tener máximo 100 caracteres")
    @Column(name = "marca", length = 100, nullable = false)
    private String marca;

    @NotBlank(message = "El modelo es obligatorio")
    @Size(max = 100, message = "El modelo debe tener máximo 100 caracteres")
    @Column(name = "modelo", length = 100, nullable = false)
    private String modelo;

    @NotBlank(message = "El serial es obligatorio")
    @Size(max = 100, message = "El serial debe tener máximo 100 caracteres")
    @Column(name = "serial", unique = true, length = 100, nullable = false)
    private String serial;

    @NotBlank(message = "La empresa o tercero es obligatorio")
    @Size(max = 200, message = "La empresa debe tener máximo 200 caracteres")
    @Column(name = "empresa_tercero", length = 200, nullable = false)
    private String empresaTercero;

    @NotBlank(message = "El contacto es obligatorio")
    @Size(max = 150, message = "El contacto debe tener máximo 150 caracteres")
    @Column(name = "contacto", length = 150, nullable = false)
    private String contacto;

    @NotBlank(message = "El teléfono de contacto es obligatorio")
    @Size(max = 20, message = "El teléfono debe tener máximo 20 caracteres")
    @Column(name = "telefono_contacto", length = 20, nullable = false)
    private String telefonoContacto;

    @NotNull(message = "El estado activo es obligatorio")
    @Column(name = "activo", nullable = false)
    private Boolean activo = true;

    // Constructor vacío
    public EquipoExternoEntity() {
    }
}