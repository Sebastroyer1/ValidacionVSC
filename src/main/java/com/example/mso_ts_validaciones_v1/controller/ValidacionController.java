package com.example.mso_ts_validaciones_v1.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.mso_ts_validaciones_v1.Service.ValidarService;
import com.example.mso_ts_validaciones_v1.dto.UserRequest;

@RestController
@RequestMapping("/validar")
public class ValidacionController {
    @Autowired
    private ValidarService ValidarService;
    @PostMapping
    public ResponseEntity<?> validar(@RequestBody UserRequest request){
        return ValidarService.validar(request);
    }
}
