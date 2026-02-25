package com.agendafip.repository;

import com.agendafip.entity.Evento;
import com.agendafip.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EventoRepository extends JpaRepository<Evento, Long> {
    List<Evento> findByUsuario(Usuario usuario);
    List<Evento> findByNombreEventoContainingIgnoreCase(String nombre);
}