package com.ejemplo.negocio;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    public List<Product> products;

    public ProductController() {
        this.products = new ArrayList<>();
        products.add(Product.builder().id(1L).nombre("producto 1").descripcion("Descripcion 1").precio(99.90).imagen("Imagen1").build());
        products.add(Product.builder().id(2L).nombre("producto 2").descripcion("Descripcion 2").precio(89.90).imagen("Imagen2").build());
    }

    @GetMapping("")
    public ResponseEntity<List<Product>> getAllProduct(@RequestParam(required = false) String pageSize) {
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Product product = products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        return ResponseEntity.ok(product);
    }

    @PostMapping("")
    public ResponseEntity<Void> saveProduct(@RequestBody Product product) {

        products.add(product);

        return ResponseEntity.created(URI.create("/api/v1/products".concat(product.getId().toString()))).build();
    }

    //20:35 falta editar y borrar un registro
}
