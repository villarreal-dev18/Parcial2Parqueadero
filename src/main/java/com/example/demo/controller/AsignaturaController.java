package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.AsignaturaDTO;
import com.example.demo.entity.Asignatura;
import com.example.demo.repository.AsignaturaRepository;

@RestController
@RequestMapping("/api/asignaturas")
public class AsignaturaController {

    @Autowired
    private AsignaturaRepository asignaturaRepository;

    @GetMapping
    public List<Asignatura> listar() {
        return asignaturaRepository.findAll();
    }

    @PostMapping("/crear")
    public Asignatura crear(@RequestBody Asignatura asignatura) {
        return asignaturaRepository.save(asignatura);
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<Asignatura> actualizar(@PathVariable Long id, @RequestBody Asignatura asignaturaActualizada) {
        return asignaturaRepository.findById(id)
                .map(a -> {
                    a.setNombre(asignaturaActualizada.getNombre());
                    a.setDescripcion(asignaturaActualizada.getDescripcion());
                    a.setSalon(asignaturaActualizada.getSalon());
                    a.setHorarioInicio(asignaturaActualizada.getHorarioInicio());
                    a.setHorarioFin(asignaturaActualizada.getHorarioFin());
                    a.setDocenteEncargado(asignaturaActualizada.getDocenteEncargado());
                    Asignatura actualizada = asignaturaRepository.save(a);
                    return ResponseEntity.ok(actualizada);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if(asignaturaRepository.existsById(id)) {
            asignaturaRepository.deleteById(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
