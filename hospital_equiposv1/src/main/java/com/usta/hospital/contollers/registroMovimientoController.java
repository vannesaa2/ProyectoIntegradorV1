package com.usta.hospital.controllers;

import com.usta.hospital.entities.EquipoExternoEntity;
import com.usta.hospital.entities.EstadoMovimiento;
import com.usta.hospital.entities.RegistroMovimientoEntity;
import com.usta.hospital.entities.UsuarioEntity;
import com.usta.hospital.models.services.EquipoExternoService;
import com.usta.hospital.models.services.RegistroMovimientoService;
import com.usta.hospital.models.services.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Controlador para gestionar registros de entrada/salida de equipos
 * Este es el controller principal del sistema
 */
@Controller
@RequestMapping("/movimientos")
public class registroMovimientoController {

    @Autowired
    private RegistroMovimientoService movimientoService;

    @Autowired
    private EquipoExternoService equipoService;

    @Autowired
    private UsuarioService usuarioService;

    /**
     * Listar todos los movimientos con filtros
     */
    @GetMapping
    public String listarMovimientos(
            @RequestParam(value = "estado", required = false) String estado,
            @RequestParam(value = "serial", required = false) String serial,
            @RequestParam(value = "empresa", required = false) String empresa,
            @RequestParam(value = "fechaInicio", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fechaInicio,
            @RequestParam(value = "fechaFin", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fechaFin,
            Model model) {

        EstadoMovimiento estadoEnum = null;
        if (estado != null && !estado.isEmpty()) {
            try {
                estadoEnum = EstadoMovimiento.valueOf(estado.toUpperCase());
            } catch (IllegalArgumentException e) {
                // Estado inválido, se ignora
            }
        }

        List<RegistroMovimientoEntity> movimientos = movimientoService.listarFiltrado(
                estadoEnum, serial, empresa, fechaInicio, fechaFin
        );

        model.addAttribute("movimientos", movimientos);
        model.addAttribute("estado", estado);
        model.addAttribute("serial", serial);
        model.addAttribute("empresa", empresa);
        model.addAttribute("fechaInicio", fechaInicio);
        model.addAttribute("fechaFin", fechaFin);
        model.addAttribute("title", "Historial de Movimientos");

        return "movimientos/listarMovimientos";
    }

    /**
     * Vista operativa: Equipos actualmente dentro del hospital
     * REQUERIMIENTO CLAVE DEL DOCUMENTO
     */
    @GetMapping("/dentro")
    public String equiposDentro(Model model) {
        List<RegistroMovimientoEntity> equiposDentro = movimientoService.findAllEquiposDentro();

        model.addAttribute("movimientos", equiposDentro);
        model.addAttribute("title", "Equipos Actualmente Dentro del Hospital");

        return "movimientos/equiposDentro";
    }

    /**
     * Mostrar formulario para registrar entrada de equipo
     */
    @GetMapping("/entrada/nuevo")
    public String nuevaEntrada(Model model) {
        // Cargar equipos activos para el dropdown
        List<EquipoExternoEntity> equipos = equipoService.findAllActive();

        // Cargar usuarios activos para el dropdown
        List<UsuarioEntity> usuarios = usuarioService.findAllActive();

        model.addAttribute("title", "Registrar Entrada de Equipo");
        model.addAttribute("movimiento", new RegistroMovimientoEntity());
        model.addAttribute("equipos", equipos);
        model.addAttribute("usuarios", usuarios);

        return "movimientos/formEntrada";
    }

    /**
     * Guardar nueva entrada de equipo
     */
    @PostMapping("/entrada/nuevo")
    public String guardarEntrada(
            @Valid @ModelAttribute("movimiento") RegistroMovimientoEntity movimiento,
            BindingResult result,
            @RequestParam("equipoId") Long equipoId,
            @RequestParam("usuarioId") Long usuarioId,
            RedirectAttributes redirectAttributes,
            Model model) {

        if (result.hasErrors()) {
            System.out.println("********** Errores detectados en validación *********");
            result.getAllErrors().forEach(error ->
                    System.out.println(error.getDefaultMessage())
            );

            // Recargar dropdowns
            List<EquipoExternoEntity> equipos = equipoService.findAllActive();
            List<UsuarioEntity> usuarios = usuarioService.findAllActive();
            model.addAttribute("equipos", equipos);
            model.addAttribute("usuarios", usuarios);
            model.addAttribute("title", "Registrar Entrada de Equipo");

            return "movimientos/formEntrada";
        }

        // Buscar equipo y usuario
        EquipoExternoEntity equipo = equipoService.findById(equipoId);
        UsuarioEntity usuario = usuarioService.findById(usuarioId);

        if (equipo == null || usuario == null) {
            redirectAttributes.addFlashAttribute("error", "Equipo o usuario no encontrado");
            return "redirect:/movimientos/entrada/nuevo";
        }

        // Configurar el movimiento
        movimiento.setEquipo(equipo);
        movimiento.setRegistradoPor(usuario);
        movimiento.setFechaHoraEntrada(LocalDateTime.now());
        movimiento.setEstado(EstadoMovimiento.DENTRO);
        movimiento.setFechaHoraSalida(null);  // Aún no ha salido

        movimientoService.save(movimiento);

        redirectAttributes.addFlashAttribute("success", "Entrada registrada exitosamente");
        return "redirect:/movimientos/dentro";
    }

    /**
     * Registrar salida de un equipo
     */
    @GetMapping("/salida/{id}")
    public String registrarSalida(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        RegistroMovimientoEntity movimiento = movimientoService.findById(id);

        if (movimiento == null) {
            redirectAttributes.addFlashAttribute("error", "Movimiento no encontrado");
            return "redirect:/movimientos/dentro";
        }

        if (movimiento.getEstado() == EstadoMovimiento.FUERA) {
            redirectAttributes.addFlashAttribute("error", "Este equipo ya registró su salida");
            return "redirect:/movimientos/dentro";
        }

        movimientoService.registrarSalida(id);

        redirectAttributes.addFlashAttribute("success", "Salida registrada exitosamente");
        return "redirect:/movimientos/dentro";
    }

    /**
     * Ver detalle completo de un movimiento
     */
    @GetMapping("/detalle/{id}")
    public String verDetalle(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        RegistroMovimientoEntity movimiento = movimientoService.viewDetail(id);

        if (movimiento == null) {
            redirectAttributes.addFlashAttribute("error", "Movimiento no encontrado");
            return "redirect:/movimientos";
        }

        model.addAttribute("title", "Detalle del Movimiento");
        model.addAttribute("movimiento", movimiento);

        return "movimientos/detalleMovimiento";
    }

    /**
     * Ver historial completo de movimientos de un equipo específico
     */
    @GetMapping("/historial/{idEquipo}")
    public String verHistorialEquipo(@PathVariable Long idEquipo, Model model, RedirectAttributes redirectAttributes) {
        EquipoExternoEntity equipo = equipoService.findById(idEquipo);

        if (equipo == null) {
            redirectAttributes.addFlashAttribute("error", "Equipo no encontrado");
            return "redirect:/equipos";
        }

        List<RegistroMovimientoEntity> historial = movimientoService.findByEquipo(idEquipo);

        model.addAttribute("title", "Historial del Equipo: " + equipo.getSerial());
        model.addAttribute("equipo", equipo);
        model.addAttribute("movimientos", historial);

        return "movimientos/historialEquipo";
    }

    /**
     * Mostrar formulario para editar observaciones de un movimiento
     */
    @GetMapping("/editar/{id}")
    public String editarMovimiento(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        RegistroMovimientoEntity movimiento = movimientoService.findById(id);

        if (movimiento == null) {
            redirectAttributes.addFlashAttribute("error", "Movimiento no encontrado");
            return "redirect:/movimientos";
        }

        model.addAttribute("title", "Editar Movimiento");
        model.addAttribute("movimiento", movimiento);

        return "movimientos/formEditar";
    }

    /**
     * Actualizar observaciones de un movimiento
     */
    @PostMapping("/editar/{id}")
    public String actualizarMovimiento(
            @PathVariable Long id,
            @RequestParam("observacion") String observacion,
            RedirectAttributes redirectAttributes) {

        RegistroMovimientoEntity movimiento = movimientoService.findById(id);

        if (movimiento == null) {
            redirectAttributes.addFlashAttribute("error", "Movimiento no encontrado");
            return "redirect:/movimientos";
        }

        movimiento.setObservacion(observacion);
        movimientoService.actualizarMovimiento(movimiento);

        redirectAttributes.addFlashAttribute("success", "Movimiento actualizado exitosamente");
        return "redirect:/movimientos/detalle/" + id;
    }
}