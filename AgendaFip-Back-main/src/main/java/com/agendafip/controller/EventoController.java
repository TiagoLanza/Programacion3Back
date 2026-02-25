package com.agendafip.controller;

import com.agendafip.dto.EventoDTO;
import com.agendafip.dto.ResponseDTO;
import com.agendafip.service.EventoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/eventos")
@CrossOrigin(originPatterns = "*", maxAge = 3600, allowCredentials = "true")
public class EventoController {

    @Autowired
    private EventoService eventoService;

    // Crear nuevo evento
    @PostMapping
    public ResponseEntity<ResponseDTO> crearEvento(@RequestBody EventoDTO eventoDTO) {
        try {
            EventoDTO eventoCreado = eventoService.crearEvento(eventoDTO);
            return ResponseEntity.ok(ResponseDTO.success("Evento creado correctamente", eventoCreado));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ResponseDTO.error(e.getMessage()));
        }
    }

    // Obtener evento por ID
    @GetMapping("/{idEvento}")
    public ResponseEntity<ResponseDTO> obtenerEvento(@PathVariable Long idEvento) {
        return eventoService.obtenerEventoPorId(idEvento)
                .map(evento -> ResponseEntity.ok(ResponseDTO.success("Evento encontrado", evento)))
                .orElse(ResponseEntity.notFound().build());
    }

    // Obtener eventos por usuario
    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<ResponseDTO> obtenerEventosPorUsuario(@PathVariable Long idUsuario) {
        try {
            List<EventoDTO> eventos = eventoService.obtenerEventosPorUsuario(idUsuario);
            return ResponseEntity.ok(ResponseDTO.success("Eventos obtenidos correctamente", eventos));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ResponseDTO.error(e.getMessage()));
        }
    }

    // Buscar eventos por nombre
    @GetMapping("/buscar/{nombre}")
    public ResponseEntity<ResponseDTO> buscarEventos(@PathVariable String nombre) {
        List<EventoDTO> eventos = eventoService.buscarEventosPorNombre(nombre);
        return ResponseEntity.ok(ResponseDTO.success("Búsqueda completada", eventos));
    }

    // Obtener todos los eventos
    @GetMapping
    public ResponseEntity<ResponseDTO> obtenerTodosLosEventos() {
        List<EventoDTO> eventos = eventoService.obtenerTodosLosEventos();
        return ResponseEntity.ok(ResponseDTO.success("Eventos obtenidos correctamente", eventos));
    }

    // Actualizar evento
    @PutMapping("/{idEvento}")
    public ResponseEntity<ResponseDTO> actualizarEvento(
            @PathVariable Long idEvento,
            @RequestBody EventoDTO eventoDTO) {
        try {
            EventoDTO eventoActualizado = eventoService.actualizarEvento(idEvento, eventoDTO);
            return ResponseEntity.ok(ResponseDTO.success("Evento actualizado correctamente", eventoActualizado));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ResponseDTO.error(e.getMessage()));
        }
    }

    // Eliminar evento
    @DeleteMapping("/{idEvento}")
    public ResponseEntity<ResponseDTO> eliminarEvento(@PathVariable Long idEvento) {
        if (eventoService.eliminarEvento(idEvento)) {
            return ResponseEntity.ok(ResponseDTO.success("Evento eliminado correctamente"));
        }
        return ResponseEntity.notFound().build();
    }
}