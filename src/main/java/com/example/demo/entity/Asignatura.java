package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "asignaturas")
public class Asignatura {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 30, nullable=false)
    private String nombre;

    @Column(length = 100)
    private String descripcion;

    private Integer salon; 

    private String horarioInicio;
    private String horarioFin;
    
    private String docenteEncargado;
}
