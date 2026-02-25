package com.agendafip.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

/**
 * DTO para transferencia de datos de Evento.
 * Incluye validaciones Bean Validation.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EventoDTO {

    private Long idEvento;

    @NotBlank(message = "El nombre del evento es obligatorio")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    private String nombreEvento;

    @Size(max = 255, message = "La nota no puede superar los 255 caracteres")
    private String nota;

    @NotNull(message = "La fecha es obligatoria")
    @Future(message = "La fecha del evento debe ser futura")
    private LocalDate fecha;

    @NotNull(message = "La hora es obligatoria")
    private LocalTime hora;

    // ✅ NUEVO: Ubicación (reemplaza archivo)
    private UbicacionDTO ubicacion;

    // ✅ NUEVO: Categoría (opcional)
    private Long idCategoria;

    @NotNull(message = "El usuario es obligatorio")
    private Long idUsuario;

    private LocalDateTime fechaCreacion;
}