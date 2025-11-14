package com.usta.hospital.models.dao;

import com.usta.hospital.entities.EstadoMovimiento;
import com.usta.hospital.entities.RegistroMovimientoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DAO para la entidad RegistroMovimiento
 * Maneja operaciones CRUD y consultas personalizadas de movimientos de equipos
 */
public interface RegistroMovimientoDao extends JpaRepository<RegistroMovimientoEntity, Long> {

    @Transactional
    @Query("SELECT M FROM RegistroMovimientoEntity M WHERE M.idMovimiento=?1")
    public RegistroMovimientoEntity viewDetail(Long idMovimiento);

    @Transactional
    @Query("SELECT M FROM RegistroMovimientoEntity M ORDER BY M.fechaHoraEntrada DESC")
    List<RegistroMovimientoEntity> findAllOrderByFechaEntrada();

    @Transactional
    @Query("SELECT M FROM RegistroMovimientoEntity M WHERE M.estado = 'DENTRO' ORDER BY M.fechaHoraEntrada DESC")
    List<RegistroMovimientoEntity> findAllEquiposDentro();

    @Transactional
    @Query("SELECT M FROM RegistroMovimientoEntity M WHERE M.equipo.idEquipo=?1 ORDER BY M.fechaHoraEntrada DESC")
    List<RegistroMovimientoEntity> findByEquipo(Long idEquipo);

    @Transactional
    @Query("""
     SELECT m
     FROM RegistroMovimientoEntity m
     WHERE (:estado IS NULL OR m.estado = :estado)
     AND (:serial IS NULL OR LOWER(m.equipo.serial) LIKE :serial)
     AND (:empresa IS NULL OR LOWER(m.equipo.empresaTercero) LIKE :empresa)
     AND (:fechaInicio IS NULL OR m.fechaHoraEntrada >= :fechaInicio)
     AND (:fechaFin IS NULL OR m.fechaHoraEntrada <= :fechaFin)
     ORDER BY m.fechaHoraEntrada DESC""")
    List<RegistroMovimientoEntity> search(
            @Param("estado") EstadoMovimiento estado,
            @Param("serial") String serialPattern,
            @Param("empresa") String empresaPattern,
            @Param("fechaInicio") LocalDateTime fechaInicio,
            @Param("fechaFin") LocalDateTime fechaFin
    );
}