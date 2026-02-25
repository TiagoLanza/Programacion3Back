package com.agendafip.dto;

import lombok.Data;

@Data
public class ResponseDTO {
    private boolean success;
    private String message;
    private Object data;

    public ResponseDTO() {}

    public ResponseDTO(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public ResponseDTO(boolean success, String message, Object data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }

    public static ResponseDTO success(String message) {
        return new ResponseDTO(true, message);
    }

    public static ResponseDTO success(String message, Object data) {
        return new ResponseDTO(true, message, data);
    }

    public static ResponseDTO error(String message) {
        return new ResponseDTO(false, message);
    }
}