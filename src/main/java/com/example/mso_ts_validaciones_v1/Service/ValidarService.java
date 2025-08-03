package com.example.mso_ts_validaciones_v1.Service;

import org.springframework.http.ResponseEntity;

import com.example.mso_ts_validaciones_v1.dto.UserRequest;

public interface ValidarService {
    ResponseEntity<?> validar(UserRequest request);
}
