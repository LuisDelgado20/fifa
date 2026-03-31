package com.upiiz.db.controllers;

import com.upiiz.db.entities.JugadorEntity;
import com.upiiz.db.services.JugadorServicelmpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/jugadores")
public class JugadorController {

    @Autowired
    private JugadorServicelmpl jugadorServicelmpl; // Esta es tu "llave" para usar los métodos

    @GetMapping
    public String jugadores(Model model) {
        List<JugadorEntity> listadoJugadores = jugadorServicelmpl.listarJugadores();
        model.addAttribute("jugadores", listadoJugadores);
        return "listado-jugadores";
    }

    @GetMapping("/nuevo")
    public String formularioNuevo(Model model) {
        model.addAttribute("jugador", new JugadorEntity());
        return "agregar-jugador";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("jugador") JugadorEntity jugador) {
        // CORRECCIÓN: Usa la variable 'jugadorServicelmpl', no la Interfaz 'JugadorService'
        jugadorServicelmpl.guardarJugador(jugador);
        return "redirect:/jugadores";
    }

    @GetMapping("/eliminar/{id}")
    public String mostrarConfirmacionEliminar(@PathVariable Long id, Model model) {
        model.addAttribute("jugador", jugadorServicelmpl.buscarJugadorPorId(id));
        return "eliminar-jugador";
    }

    @PostMapping("/eliminar/{id}")
    public String confirmarEliminar(@PathVariable Long id) {
        jugadorServicelmpl.eliminarJugador(id);
        return "redirect:/jugadores";
    }

    @GetMapping("/actualizar/{id}")
    public String formularioActualizar(@PathVariable("id") Long id, Model model) {
        // CORRECCIÓN: Usa el servicio para buscar, no el Repositorio directamente
        JugadorEntity jugador = jugadorServicelmpl.buscarJugadorPorId(id);
        model.addAttribute("jugador", jugador);
        return "actualizar-jugador";
    }
}
