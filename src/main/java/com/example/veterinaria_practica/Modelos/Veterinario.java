package com.example.veterinaria_practica.Modelos;

import com.example.veterinaria_practica.Modelos.Enum.Especialidad;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "veterinario")
public class Veterinario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_veterinario;

    private String nombre;
    private String apellido;
    private String matricula;

    //@Enumerated(EnumType.STRING) // Guarda el nombre del enum como String en la DB
    private String especialidad;

    private String telefono;
    private String email;
}