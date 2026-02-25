package com.agendafip.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad Ubicacion: Almacena coordenadas GPS y dirección de un evento.
 * Reemplaza el campo 'archivo' de Evento.
 */
@Entity
@Table(name = "ubicacion")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Ubicacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idUbicacion;

    @OneToOne
    @JoinColumn(name = "id_evento", nullable = false, unique = true)
    private Evento evento;

    @Column(nullable = false, length = 255)
    private String direccion;  // "Av. Corrientes 1234, CABA"

    @Column(nullable = false, precision = 10)  // ✅ SIN SCALE
    private Double latitud;  // -34.6036840

    @Column(nullable = false, precision = 10)  // ✅ SIN SCALE
    private Double longitud;  // -58.3815590

    private String referencia;  // "Frente al shopping"

    private String googleMapsLink;  // Link generado: https://maps.google.com/?q=lat,lng
}