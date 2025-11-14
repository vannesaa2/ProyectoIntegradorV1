package com.usta.hospital.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Entidad que representa los usuarios del sistema
 * Cada usuario tiene un rol asignado que determina sus permisos
 */
@Data
@Entity
@Table(name = "USUARIOS")
public class UsuarioEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Long idUsuario;

    @NotNull(message = "El nombre es obligatorio")
    @Size(min = 1, max = 60, message = "El nombre debe tener entre 1 y 60 caracteres")
    @Column(name = "nombre", length = 60, nullable = false)
    private String nombre;

    @NotNull(message = "El apellido es obligatorio")
    @Size(min = 1, max = 60, message = "El apellido debe tener entre 1 y 60 caracteres")
    @Column(name = "apellido", length = 60, nullable = false)
    private String apellido;

    @NotNull(message = "El email es obligatorio")
    @Email(message = "Formato de email inválido")
    @Size(max = 150, message = "El email debe tener máximo 150 caracteres")
    @Column(name = "email", unique = true, length = 150, nullable = false)
    private String email;

    @NotNull(message = "La clave es obligatoria")
    @Size(min = 1, max = 100, message = "La clave debe tener entre 1 y 100 caracteres")
    @Column(name = "clave", length = 100, nullable = false)
    private String clave;

    @NotNull(message = "El estado es obligatorio")
    @Column(name = "estado", nullable = false)
    private Boolean estado = true;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "fecha_registro")
    private LocalDate fechaRegistro = LocalDate.now();

    @NotNull(message = "El rol es obligatorio")
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "rol_id", nullable = false)
    private RolEntity rol;

    // Constructor vacío
    public UsuarioEntity() {
    }
}