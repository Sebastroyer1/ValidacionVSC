package com.example.mso_ts_validaciones_v1.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserRequest {
    private String nombre;
    private String apellido;
    private String fechaNacimiento;
    private int idSeguro;
    private int idGenero;
}
