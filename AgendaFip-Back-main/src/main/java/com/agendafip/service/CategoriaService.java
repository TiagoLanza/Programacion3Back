package com.agendafip.service;

import com.agendafip.entity.Categoria;
import java.util.List;
import java.util.Optional;

public interface CategoriaService {
    List<Categoria> obtenerTodasLasCategorias();
    Optional<Categoria> obtenerCategoriaPorId(Long id);
    Categoria crearCategoria(Categoria categoria);
}