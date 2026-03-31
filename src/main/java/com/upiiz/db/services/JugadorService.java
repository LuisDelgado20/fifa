package com.upiiz.db.services;

import com.upiiz.db.entities.JugadorEntity;

import java.util.List;

public interface JugadorService {
    //agregar los metodos que falten

    JugadorEntity guardarJugador(JugadorEntity jugador);
    List<JugadorEntity> listarJugadores();
    JugadorEntity actualizarJugador(JugadorEntity jugador);
    JugadorEntity buscarJugadorPorId(Long id);
    void eliminarJugador(Long id);
}
