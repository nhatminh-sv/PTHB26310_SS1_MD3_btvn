package com.example.productmanagement.model.service;

import com.example.productmanagement.model.entity.Product;

import java.util.List;

public interface IProductService {
    public List<Product> getAllProducts();
    public Product addProduct(Product product);
    public Product updateProductById(Integer id, Product updatedProduct);
    public void deleteProductById(Integer id);
}
