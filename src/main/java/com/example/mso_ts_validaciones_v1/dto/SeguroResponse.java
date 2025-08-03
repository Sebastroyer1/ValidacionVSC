package com.example.mso_ts_validaciones_v1.dto;


import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SeguroResponse {
    
    private int id;
    private String nombre;
    private String descripcion;
    private int precio;
    private String beneficios;
    private int costo;
    private int edadMinima;
    private int edadMaxima;
    private List<Integer> idGeneros;
}
