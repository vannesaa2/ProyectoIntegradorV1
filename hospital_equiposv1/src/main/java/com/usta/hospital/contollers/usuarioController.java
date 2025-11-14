package com.usta.hospital.controllers;

import com.usta.hospital.entities.RolEntity;
import com.usta.hospital.entities.UsuarioEntity;
import com.usta.hospital.models.services.RolService;
import com.usta.hospital.models.services.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;

/**
 * Controlador para gestionar usuarios del sistema
 */

@Controller
@RequestMapping("/usuarios")
public class usuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private RolService rolService;

    /**
     * Listar todos los usuarios
     */
    @GetMapping
    public String listarUsuarios(Model model) {
        List<UsuarioEntity> usuarios = usuarioService.findAll();

        model.addAttribute("usuarios", usuarios);
        model.addAttribute("title", "Gestión de Usuarios");

        return "usuarios/listarUsuarios";
    }

    /**
     * Mostrar formulario para crear nuevo usuario
     */
    @GetMapping("/nuevo")
    public String nuevoUsuario(Model model) {
        // Cargar roles para el dropdown
        List<RolEntity> roles = rolService.findAll();

        model.addAttribute("title", "Registrar Nuevo Usuario");
        model.addAttribute("usuario", new UsuarioEntity());
        model.addAttribute("roles", roles);

        return "usuarios/formUsuario";
    }

    /**
     * Guardar nuevo usuario
     */
    @PostMapping("/nuevo")
    public String guardarUsuario(
            @Valid @ModelAttribute("usuario") UsuarioEntity usuario,
            BindingResult result,
            @RequestParam("rolId") Long rolId,
            RedirectAttributes redirectAttributes,
            Model model) {

        if (result.hasErrors()) {
            System.out.println("********** Errores detectados en validación *********");
            result.getAllErrors().forEach(error ->
                    System.out.println(error.getDefaultMessage())
            );

            // Recargar roles
            List<RolEntity> roles = rolService.findAll();
            model.addAttribute("roles", roles);
            model.addAttribute("title", "Registrar Nuevo Usuario");

            return "usuarios/formUsuario";
        }

        // Validar que el email no exista
        UsuarioEntity usuarioExistente = usuarioService.findByEmail(usuario.getEmail());
        if (usuarioExistente != null) {
            List<RolEntity> roles = rolService.findAll();
            model.addAttribute("roles", roles);
            model.addAttribute("title", "Registrar Nuevo Usuario");
            model.addAttribute("error", "El email ya está registrado en el sistema");
            return "usuarios/formUsuario";
        }

        // Buscar el rol
        RolEntity rol = rolService.findById(rolId);
        if (rol == null) {
            redirectAttributes.addFlashAttribute("error", "Rol no encontrado");
            return "redirect:/usuarios/nuevo";
        }

        // Configurar el usuario
        usuario.setRol(rol);
        usuario.setEstado(true);
        usuario.setFechaRegistro(LocalDate.now());

        // TODO: Aquí deberías encriptar la contraseña con BCryptPasswordEncoder
        // Por ahora se guarda en texto plano (NO RECOMENDADO EN PRODUCCIÓN)

        usuarioService.save(usuario);

        redirectAttributes.addFlashAttribute("success", "Usuario registrado exitosamente");
        return "redirect:/usuarios";
    }

    /**
     * Mostrar formulario para editar usuario
     */
    @GetMapping("/editar/{id}")
    public String editarUsuario(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        UsuarioEntity usuario = usuarioService.findById(id);

        if (usuario == null) {
            redirectAttributes.addFlashAttribute("error", "Usuario no encontrado");
            return "redirect:/usuarios";
        }

        // Cargar roles para el dropdown
        List<RolEntity> roles = rolService.findAll();

        model.addAttribute("title", "Editar Usuario");
        model.addAttribute("usuario", usuario);
        model.addAttribute("roles", roles);

        return "usuarios/formUsuario";
    }

    /**
     * Actualizar usuario existente
     */
    @PostMapping("/editar/{id}")
    public String actualizarUsuario(
            @PathVariable Long id,
            @Valid @ModelAttribute("usuario") UsuarioEntity usuario,
            BindingResult result,
            @RequestParam("rolId") Long rolId,
            RedirectAttributes redirectAttributes,
            Model model) {

        if (result.hasErrors()) {
            System.out.println("********** Errores detectados en validación *********");
            result.getAllErrors().forEach(error ->
                    System.out.println(error.getDefaultMessage())
            );

            List<RolEntity> roles = rolService.findAll();
            model.addAttribute("roles", roles);
            model.addAttribute("title", "Editar Usuario");

            return "usuarios/formUsuario";
        }

        // Validar que el email no exista en otro usuario
        UsuarioEntity usuarioExistente = usuarioService.findByEmail(usuario.getEmail());
        if (usuarioExistente != null && !usuarioExistente.getIdUsuario().equals(id)) {
            List<RolEntity> roles = rolService.findAll();
            model.addAttribute("roles", roles);
            model.addAttribute("title", "Editar Usuario");
            model.addAttribute("error", "El email ya está registrado en otro usuario");
            return "usuarios/formUsuario";
        }

        // Buscar el rol
        RolEntity rol = rolService.findById(rolId);
        if (rol == null) {
            redirectAttributes.addFlashAttribute("error", "Rol no encontrado");
            return "redirect:/usuarios/editar/" + id;
        }

        usuario.setIdUsuario(id);
        usuario.setRol(rol);
        usuarioService.actualizarUsuario(usuario);

        redirectAttributes.addFlashAttribute("success", "Usuario actualizado exitosamente");
        return "redirect:/usuarios";
    }

    /**
     * Ver detalle completo de un usuario
     */
    @GetMapping("/detalle/{id}")
    public String verDetalle(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        UsuarioEntity usuario = usuarioService.viewDetail(id);

        if (usuario == null) {
            redirectAttributes.addFlashAttribute("error", "Usuario no encontrado");
            return "redirect:/usuarios";
        }

        model.addAttribute("title", "Detalle del Usuario");
        model.addAttribute("usuario", usuario);

        return "usuarios/detalleUsuario";
    }

    /**
     * Desactivar un usuario (no lo elimina)
     */
    @GetMapping("/desactivar/{id}")
    public String desactivarUsuario(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        UsuarioEntity usuario = usuarioService.findById(id);

        if (usuario == null) {
            redirectAttributes.addFlashAttribute("error", "Usuario no encontrado");
            return "redirect:/usuarios";
        }

        usuarioService.changeState(id);

        redirectAttributes.addFlashAttribute("success", "Usuario desactivado exitosamente");
        return "redirect:/usuarios";
    }

    /**
     * Activar un usuario
     */
    @GetMapping("/activar/{id}")
    public String activarUsuario(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        UsuarioEntity usuario = usuarioService.findById(id);

        if (usuario == null) {
            redirectAttributes.addFlashAttribute("error", "Usuario no encontrado");
            return "redirect:/usuarios";
        }

        usuario.setEstado(true);
        usuarioService.actualizarUsuario(usuario);

        redirectAttributes.addFlashAttribute("success", "Usuario activado exitosamente");
        return "redirect:/usuarios";
    }
}