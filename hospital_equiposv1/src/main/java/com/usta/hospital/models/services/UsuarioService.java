package com.usta.hospital.models.services;

import com.usta.hospital.entities.UsuarioEntity;

import java.util.List;

/**
 * Interfaz de servicio para la entidad Usuario
 */
public interface UsuarioService {
    public List<UsuarioEntity> findAll();
    public void save(UsuarioEntity usuario);
    public UsuarioEntity findById(Long id);
    public void deleteById(Long id);
    public UsuarioEntity actualizarUsuario(UsuarioEntity usuario);
    public UsuarioEntity viewDetail(Long id);
    public UsuarioEntity findByEmail(String email);
    public void changeState(Long id);
    public List<UsuarioEntity> findAllActive();
}