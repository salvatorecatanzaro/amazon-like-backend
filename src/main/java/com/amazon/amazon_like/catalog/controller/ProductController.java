package com.amazon.amazon_like.catalog.controller;

import com.amazon.amazon_like.catalog.dto.ProductDTO;
import com.amazon.amazon_like.catalog.service.ProductService;
import com.amazon.amazon_like.common.ProductNotCreatedException;
import com.amazon.amazon_like.common.ProductNotDeletedException;
import com.amazon.amazon_like.common.ProductNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    ProductService productService;

    @GetMapping("/{id}")
    public ProductDTO getProductById(@PathVariable("id") Long id){
        return productService.getProductById(id);
    }

    @GetMapping("/")
    public List<ProductDTO> getProducts(){
        return productService.getProducts();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDTO> updateProductById(@PathVariable("id") Long id, @RequestBody ProductDTO productDTO){

        try {
            return ResponseEntity.ok(productService.updateProduct(id, productDTO));
        }catch(ProductNotFoundException e){
            System.out.println("ERROR the product doesn't exist " + e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/")
    public ResponseEntity<ProductDTO> createProduct(@RequestBody ProductDTO productDTO){
        try {
            return ResponseEntity.ok(productService.saveProduct(productDTO));
        }catch(ProductNotCreatedException e){
            return ResponseEntity.internalServerError().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ProductDTO> deleteProduct(@PathVariable("id") Long id){
        try {
            return ResponseEntity.ok(productService.deleteProduct(id));
        }catch(ProductNotDeletedException e){
            return ResponseEntity.internalServerError().build();
        }
    }
}
