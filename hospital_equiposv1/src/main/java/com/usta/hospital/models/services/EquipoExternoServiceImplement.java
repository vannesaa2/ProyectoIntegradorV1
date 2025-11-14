package com.usta.hospital.models.services;

import com.usta.hospital.entities.EquipoExternoEntity;
import com.usta.hospital.models.dao.EquipoExternoDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

/**
 * Implementación del servicio para la entidad EquipoExterno
 * Transformación de ClienteServiceImplement → EquipoExternoServiceImplement
 */
@Service
public class EquipoExternoServiceImplement implements EquipoExternoService {

    @Autowired
    private EquipoExternoDao equipoDao;

    @Override
    @Transactional
    public List<EquipoExternoEntity> findAll() {
        return equipoDao.findAllByOrderByMarcaAscModeloAsc();
    }

    @Override
    @Transactional
    public void save(EquipoExternoEntity equipo) {
        equipoDao.save(equipo);
    }

    @Override
    @Transactional
    public EquipoExternoEntity findById(Long id) {
        return equipoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        equipoDao.deleteById(id);
    }

    @Override
    @Transactional
    public EquipoExternoEntity actualizarEquipo(EquipoExternoEntity equipo) {
        return equipoDao.save(equipo);
    }

    @Override
    @Transactional
    public EquipoExternoEntity viewDetail(Long id) {
        return equipoDao.viewDetail(id);
    }

    @Override
    @Transactional
    public EquipoExternoEntity findBySerial(String serial) {
        return equipoDao.findBySerial(serial);
    }

    @Override
    @Transactional
    public List<EquipoExternoEntity> findAllActive() {
        return equipoDao.findAllActiveOrderByMarcaAscModeloAsc();
    }

    @Override
    @Transactional
    public List<EquipoExternoEntity> listarFiltrado(String serial, String marca, String empresa, Boolean activo) {
        String ser = normalize(serial);
        String mar = normalize(marca);
        String emp = normalize(empresa);

        String serPat = (ser == null) ? null : "%" + ser.toLowerCase(Locale.ROOT) + "%";
        String marPat = (mar == null) ? null : "%" + mar.toLowerCase(Locale.ROOT) + "%";
        String empPat = (emp == null) ? null : "%" + emp.toLowerCase(Locale.ROOT) + "%";

        if (serPat == null && marPat == null && empPat == null && activo == null) {
            return equipoDao.findAllByOrderByMarcaAscModeloAsc();
        }

        return equipoDao.search(serPat, marPat, empPat, activo);
    }

    private String normalize(String s) {
        if (s == null) return null;
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }
}