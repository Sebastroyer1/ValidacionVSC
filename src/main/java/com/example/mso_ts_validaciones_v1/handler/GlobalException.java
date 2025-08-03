package com.example.mso_ts_validaciones_v1.handler;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.example.mso_ts_validaciones_v1.dto.ValidarResponse;
import com.example.mso_ts_validaciones_v1.exception.NotFoundException;

@RestControllerAdvice
public class GlobalException {
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String, Object>> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
            "codigo", 400,
            "respuesta", "El identificador ingresado no es valido"
        )   );
    }
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ValidarResponse> handlerNotFoundException(NotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ValidarResponse(
                400, ex.getMessage()
        ));
    }
}
