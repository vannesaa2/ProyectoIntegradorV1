package com.usta.hospital.models.services;

import com.usta.hospital.entities.UsuarioEntity;
import com.usta.hospital.models.dao.UsuarioDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementación del servicio para la entidad Usuario
 */
@Service
public class UsuarioServiceImplement implements UsuarioService {

    @Autowired
    private UsuarioDao usuarioDao;

    @Override
    @Transactional
    public List<UsuarioEntity> findAll() {
        return usuarioDao.findAllOrderByApellidoAscNombreAsc();
    }

    @Override
    @Transactional
    public void save(UsuarioEntity usuario) {
        usuarioDao.save(usuario);
    }

    @Override
    @Transactional
    public UsuarioEntity findById(Long id) {
        return usuarioDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        usuarioDao.deleteById(id);
    }

    @Override
    @Transactional
    public UsuarioEntity actualizarUsuario(UsuarioEntity usuario) {
        return usuarioDao.save(usuario);
    }

    @Override
    @Transactional
    public UsuarioEntity viewDetail(Long id) {
        return usuarioDao.viewDetail(id);
    }

    @Override
    @Transactional
    public UsuarioEntity findByEmail(String email) {
        return usuarioDao.findByEmail(email);
    }

    @Override
    @Transactional
    public void changeState(Long id) {
        usuarioDao.changeState(id);
    }

    @Override
    @Transactional
    public List<UsuarioEntity> findAllActive() {
        return usuarioDao.findAllActiveOrderByApellidoAscNombreAsc();
    }
}