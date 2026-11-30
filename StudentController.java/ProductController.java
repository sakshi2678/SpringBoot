
package com.marvellous.StudentAPI.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    // 1. GET: Display all products
    @GetMapping
    public List<String> getProducts() {
        return Arrays.asList("Laptop", "Mobile");
    }

    // 2. POST: Create product
    @PostMapping
    public ResponseEntity<String> createProduct() {
        return ResponseEntity
                .status(201)
                .body("Product created");
    }

    // 3. PUT: Update product
    @PutMapping("/{id}")
    public ResponseEntity<String> updateProduct(
            @PathVariable int id) {

        return ResponseEntity.ok(
                "Product updated with id: " + id
        );
    }

    // 4. DELETE: Delete product
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(
            @PathVariable int id) {

        return ResponseEntity.ok(
                "Product deleted with id: " + id
        );
    }
}
