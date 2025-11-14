package com.usta.hospital.models.dao;

import com.usta.hospital.entities.RolEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

/**
 * DAO para la entidad Rol
 * Maneja los roles del sistema: ADMIN, SEGURIDAD, BIOMEDICO
 */
public interface RolDao extends JpaRepository<RolEntity, Long> {

    @Transactional
    @Query("SELECT R FROM RolEntity R WHERE R.nombreRol=?1")
    public RolEntity findByNombreRol(String nombreRol);
}