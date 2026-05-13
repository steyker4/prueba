package com.example.veterinaria_practica.repositorio;

import com.example.veterinaria_practica.Modelos.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MascotaRepository extends JpaRepository<Mascota,Long> {
}
