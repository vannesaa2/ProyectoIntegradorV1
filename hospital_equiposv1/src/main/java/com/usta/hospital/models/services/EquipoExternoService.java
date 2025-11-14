package com.usta.hospital.models.services;

import com.usta.hospital.entities.EquipoExternoEntity;

import java.util.List;

/**
 * Interfaz de servicio para la entidad EquipoExterno
 * Transformación de ClienteService → EquipoExternoService
 */
public interface EquipoExternoService {
    public List<EquipoExternoEntity> findAll();
    public void save(EquipoExternoEntity equipo);
    public EquipoExternoEntity findById(Long id);
    public void deleteById(Long id);
    public EquipoExternoEntity actualizarEquipo(EquipoExternoEntity equipo);
    public EquipoExternoEntity viewDetail(Long id);
    public EquipoExternoEntity findBySerial(String serial);
    public List<EquipoExternoEntity> findAllActive();
    public List<EquipoExternoEntity> listarFiltrado(String serial, String marca, String empresa, Boolean activo);
}