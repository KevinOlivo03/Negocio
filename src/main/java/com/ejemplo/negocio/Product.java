package com.ejemplo.negocio;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    private Long id;
    private String nombre;
    private String descripcion;
    private Double precio;
    private String imagen;
}
