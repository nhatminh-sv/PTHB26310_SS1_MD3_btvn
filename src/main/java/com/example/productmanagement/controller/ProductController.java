package com.example.productmanagement.controller;


import com.example.productmanagement.model.entity.Product;
import com.example.productmanagement.model.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final IProductService productService;

    @Autowired
    public ProductController(IProductService productService) {
        this.productService = productService;
    }
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }
    @PostMapping
    public Product addProduct(@RequestBody Product newProduct) {
        return productService.addProduct(newProduct);
    }
    @PutMapping("/{id}")
    public Product updateProductById(@PathVariable Integer id, @RequestBody Product updatedProduct) {
        return productService.updateProductById(id, updatedProduct);
    }
    @DeleteMapping("/{id}")
    public void deleteProductById(@PathVariable Integer id) {
        productService.deleteProductById(id);
    }
}
