package com.usta.hospital.controllers;

import com.usta.hospital.entities.EquipoExternoEntity;
import com.usta.hospital.models.services.EquipoExternoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Controlador para gestionar equipos biomédicos externos
 * Transformación de ClienteController → EquipoExternoController
 */
@Controller
@RequestMapping("/equipos")
public class equipoExternoController {

    @Autowired
    private EquipoExternoService equipoService;

    /**
     * Listar equipos con filtros opcionales
     */
    @GetMapping
    public String listarEquipos(
            @RequestParam(value = "serial", required = false) String serial,
            @RequestParam(value = "marca", required = false) String marca,
            @RequestParam(value = "empresa", required = false) String empresa,
            @RequestParam(value = "activo", required = false) Boolean activo,
            Model model) {

        List<EquipoExternoEntity> equipos = equipoService.listarFiltrado(serial, marca, empresa, activo);

        model.addAttribute("equipos", equipos);
        model.addAttribute("serial", serial);
        model.addAttribute("marca", marca);
        model.addAttribute("empresa", empresa);
        model.addAttribute("activo", activo);
        model.addAttribute("title", "Listado de Equipos Biomédicos");

        return "equipos/listarEquipos";
    }

    /**
     * Mostrar formulario para crear nuevo equipo
     */
    @GetMapping("/nuevo")
    public String nuevoEquipo(Model model) {
        model.addAttribute("title", "Registrar Nuevo Equipo");
        model.addAttribute("equipo", new EquipoExternoEntity());
        return "equipos/formEquipo";
    }

    /**
     * Guardar nuevo equipo
     */
    @PostMapping("/nuevo")
    public String guardarEquipo(
            @Valid @ModelAttribute("equipo") EquipoExternoEntity equipo,
            BindingResult result,
            RedirectAttributes redirectAttributes,
            Model model) {

        // Validar errores de validación
        if (result.hasErrors()) {
            System.out.println("********** Errores detectados en validación *********");
            result.getAllErrors().forEach(error ->
                    System.out.println(error.getDefaultMessage())
            );
            model.addAttribute("title", "Registrar Nuevo Equipo");
            return "equipos/formEquipo";
        }

        // Validar que el serial no exista
        EquipoExternoEntity equipoExistente = equipoService.findBySerial(equipo.getSerial());
        if (equipoExistente != null) {
            model.addAttribute("title", "Registrar Nuevo Equipo");
            model.addAttribute("error", "El serial ya está registrado en el sistema");
            return "equipos/formEquipo";
        }

        // Guardar el equipo
        equipo.setActivo(true);
        equipoService.save(equipo);

        redirectAttributes.addFlashAttribute("success", "Equipo registrado exitosamente");
        return "redirect:/equipos";
    }

    /**
     * Mostrar formulario para editar equipo
     */
    @GetMapping("/editar/{id}")
    public String editarEquipo(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        EquipoExternoEntity equipo = equipoService.findById(id);

        if (equipo == null) {
            redirectAttributes.addFlashAttribute("error", "El equipo no existe");
            return "redirect:/equipos";
        }

        model.addAttribute("title", "Editar Equipo");
        model.addAttribute("equipo", equipo);
        return "equipos/formEquipo";
    }

    /**
     * Actualizar equipo existente
     */
    @PostMapping("/editar/{id}")
    public String actualizarEquipo(
            @PathVariable Long id,
            @Valid @ModelAttribute("equipo") EquipoExternoEntity equipo,
            BindingResult result,
            RedirectAttributes redirectAttributes,
            Model model) {

        if (result.hasErrors()) {
            System.out.println("********** Errores detectados en validación *********");
            result.getAllErrors().forEach(error ->
                    System.out.println(error.getDefaultMessage())
            );
            model.addAttribute("title", "Editar Equipo");
            return "equipos/formEquipo";
        }

        // Validar que el serial no exista en otro equipo
        EquipoExternoEntity equipoExistente = equipoService.findBySerial(equipo.getSerial());
        if (equipoExistente != null && !equipoExistente.getIdEquipo().equals(id)) {
            model.addAttribute("title", "Editar Equipo");
            model.addAttribute("error", "El serial ya está registrado en otro equipo");
            return "equipos/formEquipo";
        }

        equipo.setIdEquipo(id);
        equipoService.actualizarEquipo(equipo);

        redirectAttributes.addFlashAttribute("success", "Equipo actualizado exitosamente");
        return "redirect:/equipos";
    }

    /**
     * Ver detalle completo de un equipo
     */
    @GetMapping("/detalle/{id}")
    public String verDetalle(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        EquipoExternoEntity equipo = equipoService.viewDetail(id);

        if (equipo == null) {
            redirectAttributes.addFlashAttribute("error", "El equipo no existe");
            return "redirect:/equipos";
        }

        model.addAttribute("title", "Detalle del Equipo");
        model.addAttribute("equipo", equipo);
        return "equipos/detalleEquipo";
    }

    /**
     * Desactivar un equipo (no lo elimina)
     */
    @GetMapping("/desactivar/{id}")
    public String desactivarEquipo(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        EquipoExternoEntity equipo = equipoService.findById(id);

        if (equipo == null) {
            redirectAttributes.addFlashAttribute("error", "El equipo no existe");
            return "redirect:/equipos";
        }

        equipo.setActivo(false);
        equipoService.actualizarEquipo(equipo);

        redirectAttributes.addFlashAttribute("success", "Equipo desactivado exitosamente");
        return "redirect:/equipos";
    }

    /**
     * Activar un equipo
     */
    @GetMapping("/activar/{id}")
    public String activarEquipo(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        EquipoExternoEntity equipo = equipoService.findById(id);

        if (equipo == null) {
            redirectAttributes.addFlashAttribute("error", "El equipo no existe");
            return "redirect:/equipos";
        }

        equipo.setActivo(true);
        equipoService.actualizarEquipo(equipo);

        redirectAttributes.addFlashAttribute("success", "Equipo activado exitosamente");
        return "redirect:/equipos";
    }
}