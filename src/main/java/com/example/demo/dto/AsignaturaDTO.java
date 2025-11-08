package com.example.demo.dto;

import lombok.Data;

@Data
public class AsignaturaDTO {
    private String nombre;
    private String descripcion;
    private Integer salon;
    private String horarioInicio;
    private String horarioFin;
    private String docenteEncargado;

}