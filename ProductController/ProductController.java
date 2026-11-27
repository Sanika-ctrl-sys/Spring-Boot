package com.example.ProductController;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



import java.util.Arrays;
import java.util.List;

@RestController
public class ProductController
{
    @GetMapping("/products")
    public List<String>getProducts()
    {
        return Arrays.asList("Laptop","Mobile");
    }

    @PostMapping("/products")
    public ResponseEntity<String>createProduct()
    {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Product created");
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<String>updateProduct(@PathVariable int id)
    {
        return ResponseEntity.ok("Product update with id:"+id);
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<String>deleteProduct(@PathVariable int id)
    {
        return ResponseEntity.ok("Product deleted with id :"+id);
    }
}
