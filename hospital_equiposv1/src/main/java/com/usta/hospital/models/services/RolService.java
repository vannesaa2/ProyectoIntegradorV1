package com.usta.hospital.models.services;

import com.usta.hospital.entities.RolEntity;

import java.util.List;

/**
 * Interfaz de servicio para la entidad Rol
 */
public interface RolService {
    public List<RolEntity> findAll();
    public void save(RolEntity rol);
    public RolEntity findById(Long id);
    public RolEntity findByNombreRol(String nombreRol);
}