package com.agendafip.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UbicacionDTO {
    private Long idUbicacion;
    private String direccion;
    private Double latitud;
    private Double longitud;
    private String referencia;
}