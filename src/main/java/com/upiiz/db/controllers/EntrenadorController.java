package com.upiiz.db.controllers;

import com.upiiz.db.entities.EntrenadorEntity;
import com.upiiz.db.services.EntrenadorServicelmpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/entrenadores")
public class EntrenadorController {

    @Autowired
    private EntrenadorServicelmpl entrenadorServicelmpl;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("entrenadores", entrenadorServicelmpl.listarEntrenadores());
        return "listado-entrenadores";
    }

    @GetMapping("/nuevo")
    public String formularioNuevo(Model model) {
        model.addAttribute("entrenador", new EntrenadorEntity());
        return "agregar-entrenador";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("entrenador") EntrenadorEntity entrenador) {
        entrenadorServicelmpl.guardarEntrenador(entrenador);
        return "redirect:/entrenadores";
    }

    // Muestra la página de confirmación
    @GetMapping("/eliminar/{id}")
    public String mostrarConfirmacion(@PathVariable Long id, Model model) {
        model.addAttribute("entrenador", entrenadorServicelmpl.buscarEntrenadorPorId(id));
        return "eliminar-entrenador";
    }

    // Procesa el borrado real
    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        entrenadorServicelmpl.deleteEntrenador(id);
        return "redirect:/entrenadores";
    }

    @GetMapping("/actualizar/{id}")
    public String formularioActualizar(@PathVariable Long id, Model model) {
        model.addAttribute("entrenador", entrenadorServicelmpl.buscarEntrenadorPorId(id)); // Corregido
        return "actualizar-entrenador";
    }
}