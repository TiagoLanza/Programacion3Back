package com.agendafip.service;

import com.agendafip.dto.EventoDTO;
import com.agendafip.dto.UbicacionDTO;
import com.agendafip.entity.Evento;
import com.agendafip.entity.Ubicacion;
import com.agendafip.entity.Usuario;
import com.agendafip.entity.Categoria;
import com.agendafip.repository.EventoRepository;
import com.agendafip.repository.UsuarioRepository;
import com.agendafip.repository.CategoriaRepository;  // ✅ IMPORT AGREGADO
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class EventoServiceImpl implements EventoService {

    @Autowired
    private EventoRepository eventoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;  // ✅ AGREGADO

    @Override
    public EventoDTO crearEvento(EventoDTO eventoDTO) {
        // Validar usuario
        Usuario usuario = usuarioRepository.findById(eventoDTO.getIdUsuario())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // Crear evento base
        Evento evento = new Evento();
        evento.setNombreEvento(eventoDTO.getNombreEvento());
        evento.setNota(eventoDTO.getNota());
        evento.setFecha(eventoDTO.getFecha());
        evento.setHora(eventoDTO.getHora());
        evento.setFechaCreacion(LocalDateTime.now());
        evento.setUsuario(usuario);

        // ✅ Agregar categoría si existe
        if (eventoDTO.getIdCategoria() != null) {
            categoriaRepository.findById(eventoDTO.getIdCategoria())
                    .ifPresent(evento::setCategoria);
        }

        // ✅ Agregar ubicación si existe (REEMPLAZA AL ARCHIVO)
        if (eventoDTO.getUbicacion() != null) {
            Ubicacion ubicacion = new Ubicacion();
            ubicacion.setDireccion(eventoDTO.getUbicacion().getDireccion());
            ubicacion.setLatitud(eventoDTO.getUbicacion().getLatitud());
            ubicacion.setLongitud(eventoDTO.getUbicacion().getLongitud());
            ubicacion.setReferencia(eventoDTO.getUbicacion().getReferencia());

            // Generar link de Google Maps automáticamente
            ubicacion.setGoogleMapsLink(
                    String.format("https://www.google.com/maps?q=%s,%s",
                            eventoDTO.getUbicacion().getLatitud(),
                            eventoDTO.getUbicacion().getLongitud())
            );

            ubicacion.setEvento(evento);  // Relación bidireccional
            evento.setUbicacion(ubicacion);
        }

        return convertirADTO(eventoRepository.save(evento));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<EventoDTO> obtenerEventoPorId(Long idEvento) {
        return eventoRepository.findById(idEvento).map(this::convertirADTO);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EventoDTO> obtenerEventosPorUsuario(Long idUsuario) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        return eventoRepository.findByUsuario(usuario).stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<EventoDTO> buscarEventosPorNombre(String nombre) {
        return eventoRepository.findByNombreEventoContainingIgnoreCase(nombre).stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<EventoDTO> obtenerTodosLosEventos() {
        return eventoRepository.findAll().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    @Override
    public EventoDTO actualizarEvento(Long idEvento, EventoDTO eventoDTO) {
        Evento evento = eventoRepository.findById(idEvento)
                .orElseThrow(() -> new RuntimeException("Evento no encontrado"));

        // Actualizar campos básicos
        if (eventoDTO.getNombreEvento() != null) {
            evento.setNombreEvento(eventoDTO.getNombreEvento());
        }
        if (eventoDTO.getNota() != null) {
            evento.setNota(eventoDTO.getNota());
        }
        if (eventoDTO.getFecha() != null) {
            evento.setFecha(eventoDTO.getFecha());
        }
        if (eventoDTO.getHora() != null) {
            evento.setHora(eventoDTO.getHora());
        }

        // ✅ Actualizar categoría si se proporciona
        if (eventoDTO.getIdCategoria() != null) {
            categoriaRepository.findById(eventoDTO.getIdCategoria())
                    .ifPresent(evento::setCategoria);
        }

        // ✅ Actualizar o crear ubicación (REEMPLAZA AL ARCHIVO)
        if (eventoDTO.getUbicacion() != null) {
            if (evento.getUbicacion() == null) {
                // Crear nueva ubicación
                Ubicacion ubicacion = new Ubicacion();
                ubicacion.setEvento(evento);
                evento.setUbicacion(ubicacion);
            }

            Ubicacion ubicacion = evento.getUbicacion();
            ubicacion.setDireccion(eventoDTO.getUbicacion().getDireccion());
            ubicacion.setLatitud(eventoDTO.getUbicacion().getLatitud());
            ubicacion.setLongitud(eventoDTO.getUbicacion().getLongitud());
            ubicacion.setReferencia(eventoDTO.getUbicacion().getReferencia());
            ubicacion.setGoogleMapsLink(
                    String.format("https://www.google.com/maps?q=%s,%s",
                            eventoDTO.getUbicacion().getLatitud(),
                            eventoDTO.getUbicacion().getLongitud())
            );
        }

        return convertirADTO(eventoRepository.save(evento));
    }

    @Override
    public boolean eliminarEvento(Long idEvento) {
        if (eventoRepository.existsById(idEvento)) {
            eventoRepository.deleteById(idEvento);
            return true;
        }
        return false;
    }

    // Método auxiliar para convertir Entity a DTO
    private EventoDTO convertirADTO(Evento evento) {
        EventoDTO dto = new EventoDTO();
        dto.setIdEvento(evento.getIdEvento());
        dto.setNombreEvento(evento.getNombreEvento());
        dto.setNota(evento.getNota());
        dto.setFecha(evento.getFecha());
        dto.setHora(evento.getHora());
        dto.setIdUsuario(evento.getUsuario().getIdUsuario());
        dto.setFechaCreacion(evento.getFechaCreacion());

        // ✅ Agregar categoría si existe
        if (evento.getCategoria() != null) {
            dto.setIdCategoria(evento.getCategoria().getIdCategoria());
        }

        // ✅ Agregar ubicación si existe (REEMPLAZA AL ARCHIVO)
        if (evento.getUbicacion() != null) {
            Ubicacion ub = evento.getUbicacion();
            dto.setUbicacion(new UbicacionDTO(
                    ub.getIdUbicacion(),
                    ub.getDireccion(),
                    ub.getLatitud(),
                    ub.getLongitud(),
                    ub.getReferencia()
            ));
        }

        return dto;
    }
}