package com.upiiz.db.entities;

import jakarta.persistence.*;

@Entity
// Forzamos el nombre de la tabla para que coincida exactamente con tu base de datos 'fifa'
@Table(name = "entrenador")
public class EntrenadorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    // CORRECCIÓN: Usar minúscula para cumplir con el estándar Java y facilitar el mapeo
    private String experiencia;

    private int edad;

    public EntrenadorEntity() {
    }

    public EntrenadorEntity(Long id, String nombre, String experiencia, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.experiencia = experiencia; // Corregido
        this.edad = edad;
    }

    // Getters y Setters corregidos
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getExperiencia() {
        return experiencia; // Corregido
    }

    public void setExperiencia(String experiencia) {
        this.experiencia = experiencia; // Corregido
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
}