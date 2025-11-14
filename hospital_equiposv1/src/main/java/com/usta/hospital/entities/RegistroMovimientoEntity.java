package com.usta.hospital.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Entidad que representa los registros de entrada y salida de equipos externos
 * Permite la trazabilidad completa de cada equipo que ingresa al hospital
 */
@Data
@Entity
@Table(name = "REGISTROS_MOVIMIENTOS")
public class RegistroMovimientoEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_movimiento")
    private Long idMovimiento;

    @NotNull(message = "La fecha y hora de entrada es obligatoria")
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    @Column(name = "fecha_hora_entrada", nullable = false)
    private LocalDateTime fechaHoraEntrada = LocalDateTime.now();

    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    @Column(name = "fecha_hora_salida")
    private LocalDateTime fechaHoraSalida;

    @NotBlank(message = "El área destino es obligatoria")
    @Size(max = 150, message = "El área destino debe tener máximo 150 caracteres")
    @Column(name = "area_destino", length = 150, nullable = false)
    private String areaDestino;

    @NotBlank(message = "El motivo es obligatorio")
    @Size(max = 250, message = "El motivo debe tener máximo 250 caracteres")
    @Column(name = "motivo", length = 250, nullable = false)
    private String motivo;

    @NotNull(message = "El estado es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", length = 20, nullable = false)
    private EstadoMovimiento estado = EstadoMovimiento.DENTRO;

    @Size(max = 500, message = "La URL de la foto debe tener máximo 500 caracteres")
    @Column(name = "foto_url", length = 500)
    private String fotoUrl;

    @Size(max = 500, message = "La observación debe tener máximo 500 caracteres")
    @Column(name = "observacion", length = 500)
    private String observacion;

    // Relación con EquipoExterno (Many-to-One)
    @NotNull(message = "El equipo es obligatorio")
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "equipo_id", nullable = false)
    private EquipoExternoEntity equipo;

    // Relación con Usuario que registra el movimiento (Many-to-One)
    @NotNull(message = "El usuario que registra es obligatorio")
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "registrado_por", nullable = false)
    private UsuarioEntity registradoPor;

    // Constructor vacío
    public RegistroMovimientoEntity() {
    }
}