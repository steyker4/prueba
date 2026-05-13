package com.example.veterinaria_practica.Controladores;

import com.example.veterinaria_practica.Modelos.Veterinario;
import com.example.veterinaria_practica.repositorio.Repositorio;
import com.example.veterinaria_practica.repositorio.VeterinarioRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/veterinarios")
public class ControladorVeterinario {

    private final VeterinarioRepository veterinarioRepository;

    // Inyectamos la interfaz correcta
    public ControladorVeterinario(VeterinarioRepository veterinarioRepository) {
        this.veterinarioRepository = veterinarioRepository;
    }

    @GetMapping
    public List<Veterinario> listarVeterinarios() {
        return veterinarioRepository.findAll(); // findAll() es el metodo de JPA
    }
}

