package com.usta.hospital.models.services;

import com.usta.hospital.entities.RolEntity;
import com.usta.hospital.models.dao.RolDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementación del servicio para la entidad Rol
 */
@Service
public class RolServiceImplement implements RolService {

    @Autowired
    private RolDao rolDao;

    @Override
    @Transactional
    public List<RolEntity> findAll() {
        return (List<RolEntity>) rolDao.findAll();
    }

    @Override
    @Transactional
    public void save(RolEntity rol) {
        rolDao.save(rol);
    }

    @Override
    @Transactional
    public RolEntity findById(Long id) {
        return rolDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public RolEntity findByNombreRol(String nombreRol) {
        return rolDao.findByNombreRol(nombreRol);
    }
}