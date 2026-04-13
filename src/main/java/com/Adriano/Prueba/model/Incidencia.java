package com.Adriano.Prueba.model;

import java.util.concurrent.atomic.AtomicInteger;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Incidencia {

    private static final AtomicInteger contador = new AtomicInteger(1);

    private int id;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(min = 5, max = 200, message = "La descripción debe tener entre 5 y 200 caracteres")
    private String descripcion;

    @NotBlank(message = "El estado es obligatorio")
    @Size(min = 3, max = 20, message = "El estado debe tener entre 3 y 20 caracteres")
    private String estado;

    @NotBlank(message = "La prioridad es obligatoria")
    @Size(min = 3, max = 20, message = "La prioridad debe tener entre 3 y 20 caracteres")
    private String prioridad;

    @NotBlank(message = "El usuario es obligatorio")
    @Size(min = 3, max = 50, message = "El usuario debe tener entre 3 y 50 caracteres")
    private String usuario;

    @NotBlank(message = "La fecha es obligatoria")
    private String fecha;


    public Incidencia(String descripcion, String estado, String prioridad, String usuario, String fecha) {
        this.id = contador.getAndIncrement();
        this.descripcion = descripcion;
        this.estado = estado;
        this.prioridad = prioridad;
        this.usuario = usuario;
        this.fecha = fecha;
    }
}