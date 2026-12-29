package com.ejemplo.negocio;


import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class Product {

    private Long id;
    private String nombre;
    private String descripcion;
    private Double precio;
    private String imagen;
}
