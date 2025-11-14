package com.usta.hospital.models.dao;

import com.usta.hospital.entities.EquipoExternoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * DAO para la entidad EquipoExterno
 * Maneja operaciones CRUD y consultas personalizadas de equipos biomédicos
 */
public interface EquipoExternoDao extends JpaRepository<EquipoExternoEntity, Long> {

    @Transactional
    @Query("SELECT E FROM EquipoExternoEntity E WHERE E.idEquipo=?1")
    public EquipoExternoEntity viewDetail(Long idEquipo);

    @Transactional
    @Query("SELECT E FROM EquipoExternoEntity E WHERE E.serial=?1")
    public EquipoExternoEntity findBySerial(String serial);

    @Transactional
    @Query("SELECT E FROM EquipoExternoEntity E WHERE E.activo = true ORDER BY E.marca ASC, E.modelo ASC")
    List<EquipoExternoEntity> findAllActiveOrderByMarcaAscModeloAsc();

    List<EquipoExternoEntity> findAllByOrderByMarcaAscModeloAsc();

    @Transactional
    @Query("""
     SELECT e
     FROM EquipoExternoEntity e
     WHERE (:serial IS NULL OR LOWER(e.serial) LIKE :serial)
     AND (:marca IS NULL OR LOWER(e.marca) LIKE :marca)
     AND (:empresa IS NULL OR LOWER(e.empresaTercero) LIKE :empresa)
     AND (:activo IS NULL OR e.activo = :activo)
     ORDER BY e.marca ASC, e.modelo ASC""")
    List<EquipoExternoEntity> search(
            @Param("serial") String serialPattern,
            @Param("marca") String marcaPattern,
            @Param("empresa") String empresaPattern,
            @Param("activo") Boolean activo
    );
}