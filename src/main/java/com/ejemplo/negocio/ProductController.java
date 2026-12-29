package com.ejemplo.negocio;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    public List<Product> products;

    public ProductController() {
        this.products = List.of(
                Product.builder().id(1L).nombre("producto 1").descripcion("Descripcion 1").precio(99.90).imagen("Imagen1").build(),
                Product.builder().id(2L).nombre("producto 2").descripcion("Descripcion 2").precio(89.90).imagen("Imagen2").build()
        );

    }

    @GetMapping("")
    public ResponseEntity<List<Product>> getAllProduct(@RequestParam String paggeSize) {
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{id}")
    public ResponseEntity<List<Product>> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(products);//falta poner lo del minuto 08:42
        //y revisar los primeros videos para poner la configuracion de la IA Jetbrain

    }
}
