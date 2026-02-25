package com.agendafip.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad Categoria: Permite clasificar eventos (Trabajo, Personal, Salud, etc.)
 */
@Entity
@Table(name = "categoria")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCategoria;

    @Column(nullable = false, unique = true, length = 50)
    private String nombre;  // "Trabajo", "Personal", "Salud", "Estudio"

    @Column(length = 255)
    private String descripcion;

    @Column(length = 7)  // Para color en hex: #FF5733
    private String color;

    @OneToMany(mappedBy = "categoria", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Evento> eventos = new ArrayList<>();
}