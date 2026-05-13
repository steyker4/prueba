package com.example.veterinaria_practica.repositorio;

import com.example.veterinaria_practica.Modelos.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente,Long> {
}
