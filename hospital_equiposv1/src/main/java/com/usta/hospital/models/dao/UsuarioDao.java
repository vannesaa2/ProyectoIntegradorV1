package com.usta.hospital.models.dao;

import com.usta.hospital.entities.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * DAO para la entidad Usuario
 * Maneja operaciones CRUD y consultas personalizadas de usuarios
 */
public interface UsuarioDao extends JpaRepository<UsuarioEntity, Long> {

    @Transactional
    @Query("SELECT U FROM UsuarioEntity U WHERE U.idUsuario=?1")
    public UsuarioEntity viewDetail(Long idUsuario);

    @Transactional
    @Query("SELECT U FROM UsuarioEntity U WHERE U.email=?1")
    public UsuarioEntity findByEmail(String email);

    @Transactional
    @Modifying
    @Query("UPDATE UsuarioEntity SET estado = false WHERE idUsuario=?1")
    public void changeState(Long idUsuario);

    @Transactional
    @Query("SELECT U FROM UsuarioEntity U WHERE U.estado = true ORDER BY U.apellido ASC, U.nombre ASC")
    List<UsuarioEntity> findAllActiveOrderByApellidoAscNombreAsc();

    @Transactional
    @Query("SELECT U FROM UsuarioEntity U ORDER BY U.apellido ASC, U.nombre ASC")
    List<UsuarioEntity> findAllOrderByApellidoAscNombreAsc();
}