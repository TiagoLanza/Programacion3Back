package com.agendafip.controller;

import com.agendafip.dto.LoginDTO;
import com.agendafip.dto.ResponseDTO;
import com.agendafip.dto.UsuarioDTO;
import com.agendafip.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(originPatterns = "*", maxAge = 3600, allowCredentials = "true")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    // Registrar nuevo usuario
    @PostMapping("/registro")
    public ResponseEntity<ResponseDTO> registrarUsuario(@RequestBody UsuarioDTO usuarioDTO) {
        try {
            UsuarioDTO usuarioCreado = usuarioService.registrarUsuario(usuarioDTO);
            return ResponseEntity.ok(ResponseDTO.success("Usuario registrado correctamente", usuarioCreado));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ResponseDTO.error(e.getMessage()));
        }
    }

    // Login
    @PostMapping("/login")
    public ResponseEntity<ResponseDTO> login(@RequestBody LoginDTO loginDTO) {
        try {
            UsuarioDTO usuario = usuarioService.login(loginDTO);
            return ResponseEntity.ok(ResponseDTO.success("Login exitoso", usuario));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ResponseDTO.error(e.getMessage()));
        }
    }

    // Obtener usuario por ID
    @GetMapping("/{idUsuario}")
    public ResponseEntity<ResponseDTO> obtenerUsuario(@PathVariable Long idUsuario) {
        return usuarioService.obtenerUsuarioPorId(idUsuario)
                .map(usuario -> ResponseEntity.ok(ResponseDTO.success("Usuario encontrado", usuario)))
                .orElse(ResponseEntity.notFound().build());
    }

    // Obtener usuario por nombre
    @GetMapping("/nombre/{nombreUsuario}")
    public ResponseEntity<ResponseDTO> obtenerUsuarioPorNombre(@PathVariable String nombreUsuario) {
        return usuarioService.obtenerUsuarioPorNombre(nombreUsuario)
                .map(u -> ResponseEntity.ok(ResponseDTO.success("Usuario encontrado", u)))
                .orElse(ResponseEntity.notFound().build());
    }

    // Obtener todos los usuarios
    @GetMapping
    public ResponseEntity<ResponseDTO> obtenerTodosLosUsuarios() {
        List<UsuarioDTO> usuarios = usuarioService.obtenerTodosLosUsuarios();
        return ResponseEntity.ok(ResponseDTO.success("Usuarios obtenidos correctamente", usuarios));
    }

    // Actualizar usuario
    @PutMapping("/{idUsuario}")
    public ResponseEntity<ResponseDTO> actualizarUsuario(
            @PathVariable Long idUsuario,
            @RequestBody UsuarioDTO usuarioDTO) {
        try {
            UsuarioDTO usuarioActualizado = usuarioService.actualizarUsuario(idUsuario, usuarioDTO);
            return ResponseEntity.ok(ResponseDTO.success("Usuario actualizado correctamente", usuarioActualizado));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ResponseDTO.error(e.getMessage()));
        }
    }

    // Eliminar usuario
    @DeleteMapping("/{idUsuario}")
    public ResponseEntity<ResponseDTO> eliminarUsuario(@PathVariable Long idUsuario) {
        if (usuarioService.eliminarUsuario(idUsuario)) {
            return ResponseEntity.ok(ResponseDTO.success("Usuario eliminado correctamente"));
        }
        return ResponseEntity.notFound().build();
    }

    // Verificar si existe un usuario
    @GetMapping("/existe/{nombreUsuario}")
    public ResponseEntity<Boolean> existeUsuario(@PathVariable String nombreUsuario) {
        return ResponseEntity.ok(usuarioService.existeUsuario(nombreUsuario));
    }

    // Verificar si existe un email
    @GetMapping("/existe-email/{email}")
    public ResponseEntity<Boolean> existeEmail(@PathVariable String email) {
        return ResponseEntity.ok(usuarioService.existeEmail(email));
    }
}