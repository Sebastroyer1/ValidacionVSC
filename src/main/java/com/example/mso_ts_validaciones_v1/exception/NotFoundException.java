package com.example.mso_ts_validaciones_v1.exception;

public class NotFoundException extends RuntimeException {
    public NotFoundException (String message){
        super(message);
    }
}
