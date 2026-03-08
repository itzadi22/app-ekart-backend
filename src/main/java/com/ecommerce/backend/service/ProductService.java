package com.ecommerce.backend.service;

import com.ecommerce.backend.entity.Products;

import java.util.List;

public interface ProductService {

    Products saveProducts(Products products);
    List<Products> getAll();
    Products getById(Long id);
    Products updateProduct(Long id, Products updated);
    void deleteProduct(Long id);

}
