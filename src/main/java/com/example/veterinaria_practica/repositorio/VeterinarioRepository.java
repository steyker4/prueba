package com.example.veterinaria_practica.repositorio;

import com.example.veterinaria_practica.Modelos.Veterinario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VeterinarioRepository extends JpaRepository<Veterinario, Long> {
}
