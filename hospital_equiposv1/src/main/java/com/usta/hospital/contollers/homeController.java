package com.usta.hospital.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controlador para la página principal del sistema
 * Equivalente a aboutController de la veterinaria
 */
@Controller
public class homeController {

    @GetMapping(value = {"/", "/home"})
    public String verHome(Model model) {
        model.addAttribute("title", "Sistema de Control de Equipos Biomédicos");
        return "home/index";
    }

    @GetMapping(value = "/about")
    public String verAbout(Model model) {
        model.addAttribute("title", "Acerca del Sistema");
        return "home/about";
    }
}