package com.agendafip.dto;

import lombok.Data;

@Data
public class LoginDTO {
    private String nombreUsuario;
    private String contraseña;

    public LoginDTO() {}

    public LoginDTO(String nombreUsuario, String contraseña) {
        this.nombreUsuario = nombreUsuario;
        this.contraseña = contraseña;
    }
}