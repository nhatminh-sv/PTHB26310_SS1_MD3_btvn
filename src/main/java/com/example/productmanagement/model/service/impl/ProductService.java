package com.example.productmanagement.model.service.impl;

import com.example.productmanagement.model.entity.Product;
import com.example.productmanagement.model.service.IProductService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService implements IProductService {
    List<Product> products = new ArrayList<Product>();

    //get
    @Override
    public List<Product> getAllProducts() {
        return products;
    }
    //post
    @Override
    public Product addProduct(Product product) {
        Optional<Product> max = products.stream().max(Comparator.comparing(Product::getId));
        Integer newId = (max.isPresent()?max.get().getId()+1:1);
        Product newProduct = new Product(newId, product.getName(), product.getPrice());
        products.add(newProduct);
        return newProduct;
    }

    //put
    @Override
    public Product updateProductById(Integer id, Product updatedProduct) {
        for (Product product : products) {
            if (product.getId().equals(id)) {
                product.setName(updatedProduct.getName());
                product.setPrice(updatedProduct.getPrice());
                return product;
            }
        }
        return null;
    }
    @Override
    public void deleteProductById(Integer id) {
        for (Product product : products) {
            if (product.getId().equals(id)) {
                products.remove(product);
                break;
            }
        }
    }
}
