package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Asignatura;


public interface AsignaturaRepository extends JpaRepository<Asignatura, Long> {
}
