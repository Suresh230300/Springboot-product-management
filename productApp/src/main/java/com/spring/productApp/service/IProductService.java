package com.spring.productApp.service;

import java.util.List;

import com.spring.productApp.model.Product;

public interface IProductService {

    Product addProduct(Product product);

    Product updateProduct(Long id, Product product);

    void deleteProduct(Long id);

    Product getProductById(Long id);

    List<Product> getAllProducts();
}
