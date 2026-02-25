package com.agendafip.service;

import com.agendafip.dto.LoginDTO;
import com.agendafip.dto.UsuarioDTO;
import java.util.List;
import java.util.Optional;

public interface UsuarioService {
    UsuarioDTO registrarUsuario(UsuarioDTO usuarioDTO);
    UsuarioDTO login(LoginDTO loginDTO);
    Optional<UsuarioDTO> obtenerUsuarioPorId(Long idUsuario);
    Optional<UsuarioDTO> obtenerUsuarioPorNombre(String nombreUsuario);
    List<UsuarioDTO> obtenerTodosLosUsuarios();
    UsuarioDTO actualizarUsuario(Long idUsuario, UsuarioDTO usuarioDTO);
    boolean eliminarUsuario(Long idUsuario);
    boolean existeUsuario(String nombreUsuario);
    boolean existeEmail(String email);
}