package com.usta.hospital.models.services;

import com.usta.hospital.entities.EstadoMovimiento;
import com.usta.hospital.entities.RegistroMovimientoEntity;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Interfaz de servicio para la entidad RegistroMovimiento
 * Transformación de CitaService → RegistroMovimientoService
 */
public interface RegistroMovimientoService {
    public List<RegistroMovimientoEntity> findAll();
    public void save(RegistroMovimientoEntity movimiento);
    public RegistroMovimientoEntity findById(Long id);
    public RegistroMovimientoEntity actualizarMovimiento(RegistroMovimientoEntity movimiento);
    public RegistroMovimientoEntity viewDetail(Long id);
    public void registrarSalida(Long id);
    public List<RegistroMovimientoEntity> findAllEquiposDentro();
    public List<RegistroMovimientoEntity> findByEquipo(Long idEquipo);
    public List<RegistroMovimientoEntity> listarFiltrado(EstadoMovimiento estado, String serial, String empresa, LocalDateTime fechaInicio, LocalDateTime fechaFin);
}