package com.example.mso_ts_validaciones_v1.Service.impl;

import java.time.LocalDate;
import java.time.Period;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.example.mso_ts_validaciones_v1.Service.ValidarService;
import com.example.mso_ts_validaciones_v1.clientFeing.SeguroClient;
import com.example.mso_ts_validaciones_v1.dto.UserRequest;
import com.example.mso_ts_validaciones_v1.dto.ValidarResponse;
import com.example.mso_ts_validaciones_v1.exception.NotFoundException;

import feign.FeignException;

import com.example.mso_ts_validaciones_v1.dto.SeguroResponse;

@Service
public class ValidarServiceImp implements ValidarService {
    @Autowired
    private SeguroClient seguroClient;
    @Override
    public ResponseEntity<?> validar(UserRequest request) {
        try{
            ResponseEntity<SeguroResponse> response = seguroClient.getSeguro(request.getIdSeguro());
            SeguroResponse seguro = response.getBody();

            LocalDate fechaNacimiento = LocalDate.parse(request.getFechaNacimiento());
            int edad = Period.between(fechaNacimiento, LocalDate.now()).getYears();

            boolean edadValidad = edad >= seguro.getEdadMinima() && edad <= seguro.getEdadMaxima();
            boolean generoValido = seguro.getIdGeneros().contains(request.getIdGenero());

            if(edadValidad && generoValido){
                return ResponseEntity.status(200).body(new ValidarResponse(200,"Nos complace informale que cumple los requisitos para el seguro "+seguro.getNombre()));
            }else{
                return ResponseEntity.status(401).body(new ValidarResponse(401,"No cumple los requisitos para el seguro "+seguro.getNombre()));
            }
        }catch (FeignException.NotFound ex){
            throw new NotFoundException("El seguro con el ID ingresado no existe");
        }
    }
}
