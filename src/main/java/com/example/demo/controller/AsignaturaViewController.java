package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AsignaturaViewController {

    @GetMapping("/asignaturas")
    public String verAsignaturas(Model model) {
        return "asignatura"; 
    }

}

