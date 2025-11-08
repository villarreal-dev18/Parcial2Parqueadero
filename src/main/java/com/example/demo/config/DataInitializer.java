package com.example.demo.config;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.demo.entity.Rol;
import com.example.demo.entity.Usuario;
import com.example.demo.repository.RolRepository;
import com.example.demo.repository.UsuarioRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired RolRepository rolRepo;
    @Autowired UsuarioRepository usuarioRepo;
    @Autowired PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        Rol rector = rolRepo.findByNombre("ROLE_RECTOR").orElseGet(() -> rolRepo.save(new Rol("ROLE_RECTOR")));
        Rol docente = rolRepo.findByNombre("ROLE_DOCENTE").orElseGet(() -> rolRepo.save(new Rol("ROLE_DOCENTE")));
        Rol estudiante = rolRepo.findByNombre("ROLE_ESTUDIANTE").orElseGet(() -> rolRepo.save(new Rol("ROLE_ESTUDIANTE")));

        if (usuarioRepo.findByEmail("rector@uni.edu").isEmpty()) {
            Usuario u = new Usuario();
            u.setEmail("rector@uni.edu");
            u.setNombre("Rector");
            u.setPassword(passwordEncoder.encode("rector123"));
            u.setRoles(Set.of(rector));
            usuarioRepo.save(u);
        }

        if (usuarioRepo.findByEmail("docente@uni.edu").isEmpty()) {
            Usuario u = new Usuario();
            u.setEmail("docente@uni.edu");
            u.setNombre("Docente");
            u.setPassword(passwordEncoder.encode("docente123"));
            u.setRoles(Set.of(docente));
            usuarioRepo.save(u);
        }

        if (usuarioRepo.findByEmail("estudiante@uni.edu").isEmpty()) {
            Usuario u = new Usuario();
            u.setEmail("estudiante@uni.edu");
            u.setNombre("Estudiante");
            u.setPassword(passwordEncoder.encode("estudiante123"));
            u.setRoles(Set.of(estudiante));
            usuarioRepo.save(u);
        }
    }
}