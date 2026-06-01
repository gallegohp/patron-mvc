package com.gallego.modelo_mvc.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Usuario {
    private Long id;
    private String nombre;
    private String correo;
}