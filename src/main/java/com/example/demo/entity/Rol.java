package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "roles")
@NoArgsConstructor
@AllArgsConstructor
public class Rol {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable= false)
    private String nombre; // "ROLE_RECTOR", "ROLE_DOCENTE", "ROLE_ESTUDIANTE"
    
    public Rol(String nombre) {
        this.nombre = nombre;
    }
}
