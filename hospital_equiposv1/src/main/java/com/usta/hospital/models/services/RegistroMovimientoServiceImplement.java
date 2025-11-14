package com.usta.hospital.models.services;

import com.usta.hospital.entities.EstadoMovimiento;
import com.usta.hospital.entities.RegistroMovimientoEntity;
import com.usta.hospital.models.dao.RegistroMovimientoDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;

/**
 * Implementación del servicio para la entidad RegistroMovimiento
 * Transformación de CitaServiceImplement → RegistroMovimientoServiceImplement
 */
@Service
public class RegistroMovimientoServiceImplement implements RegistroMovimientoService {

    @Autowired
    private RegistroMovimientoDao movimientoDao;

    @Override
    @Transactional
    public List<RegistroMovimientoEntity> findAll() {
        return movimientoDao.findAllOrderByFechaEntrada();
    }

    @Override
    @Transactional
    public void save(RegistroMovimientoEntity movimiento) {
        movimientoDao.save(movimiento);
    }

    @Override
    @Transactional
    public RegistroMovimientoEntity findById(Long id) {
        return movimientoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public RegistroMovimientoEntity actualizarMovimiento(RegistroMovimientoEntity movimiento) {
        return movimientoDao.save(movimiento);
    }

    @Override
    @Transactional
    public RegistroMovimientoEntity viewDetail(Long id) {
        return movimientoDao.viewDetail(id);
    }

    @Override
    @Transactional
    public void registrarSalida(Long id) {
        RegistroMovimientoEntity movimiento = movimientoDao.findById(id).orElse(null);
        if (movimiento != null) {
            movimiento.setFechaHoraSalida(LocalDateTime.now());
            movimiento.setEstado(EstadoMovimiento.FUERA);
            movimientoDao.save(movimiento);
        }
    }

    @Override
    @Transactional
    public List<RegistroMovimientoEntity> findAllEquiposDentro() {
        return movimientoDao.findAllEquiposDentro();
    }

    @Override
    @Transactional
    public List<RegistroMovimientoEntity> findByEquipo(Long idEquipo) {
        return movimientoDao.findByEquipo(idEquipo);
    }

    @Override
    @Transactional
    public List<RegistroMovimientoEntity> listarFiltrado(EstadoMovimiento estado, String serial, String empresa, LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        String ser = normalize(serial);
        String emp = normalize(empresa);

        String serPat = (ser == null) ? null : "%" + ser.toLowerCase(Locale.ROOT) + "%";
        String empPat = (emp == null) ? null : "%" + emp.toLowerCase(Locale.ROOT) + "%";

        if (estado == null && serPat == null && empPat == null && fechaInicio == null && fechaFin == null) {
            return movimientoDao.findAllOrderByFechaEntrada();
        }

        return movimientoDao.search(estado, serPat, empPat, fechaInicio, fechaFin);
    }

    private String normalize(String s) {
        if (s == null) return null;
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }
}