package com.agendafip.service;

import com.agendafip.dto.EventoDTO;
import java.util.List;
import java.util.Optional;

public interface EventoService {
    EventoDTO crearEvento(EventoDTO eventoDTO);
    Optional<EventoDTO> obtenerEventoPorId(Long idEvento);
    List<EventoDTO> obtenerEventosPorUsuario(Long idUsuario);
    List<EventoDTO> buscarEventosPorNombre(String nombre);
    List<EventoDTO> obtenerTodosLosEventos();
    EventoDTO actualizarEvento(Long idEvento, EventoDTO eventoDTO);
    boolean eliminarEvento(Long idEvento);
}