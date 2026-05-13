package com.example.veterinaria_practica.repositorio;

import com.example.veterinaria_practica.Modelos.Enum.Especialidad;
import com.example.veterinaria_practica.Modelos.Veterinario;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class Repositorio{

    private final VeterinarioRepository veterinarioRepository;

    public Repositorio(VeterinarioRepository veterinarioRepository) {
        this.veterinarioRepository = veterinarioRepository;
    }

    public List<Veterinario> listarVeterinarios()
    {
        return veterinarioRepository.findAll();
    }


}
