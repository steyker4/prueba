package com.example.veterinaria_practica.Modelos.Enum;

public enum Especialidad {
    MEDICO_CLINICO("Medico clinico"),CIRUJANO("Cirujano"),RADIOLOGO("Radiologo"),OFTALMOLOGO("Oftalmologo");

    private String especialidad;

    Especialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }
}
