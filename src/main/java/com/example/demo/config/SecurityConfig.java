package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    @Bean
    public AuthenticationSuccessHandler successHandler() {
        return new SimpleUrlAuthenticationSuccessHandler("/asignaturas");
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    	http
        .csrf(csrf -> csrf.disable()) 
        .authorizeHttpRequests(auth -> auth
            .requestMatchers("/login", "/css/**", "/js/**", "/images/**").permitAll()
            .requestMatchers("/asignatura").authenticated()
            .requestMatchers("/api/asignaturas/crear", "/api/asignaturas/eliminar/**", "/api/asignaturas/actualizar/**").hasAuthority("ROLE_RECTOR")
            .requestMatchers("/api/asignaturas/actualizar/**").hasAuthority("ROLE_DOCENTE")
            .requestMatchers("/api/asignaturas/**").hasAnyAuthority("ROLE_RECTOR", "ROLE_DOCENTE", "ROLE_ESTUDIANTE")
            
            .anyRequest().authenticated()
        )
        .formLogin(form -> form
            .loginPage("/login")              
            .loginProcessingUrl("/login")     
            .defaultSuccessUrl("/asignatura", true)
            .failureUrl("/login?error=true")  
            .successHandler(successHandler())
            .permitAll()
        )
        
        .logout(logout -> logout
            .logoutUrl("/logout")
            .logoutSuccessUrl("/login?logout=true")
            .permitAll()
        )
        .httpBasic();

    return http.build();
}

    @Bean
    public AuthenticationManager authManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}