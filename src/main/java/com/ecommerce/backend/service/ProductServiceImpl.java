package com.ecommerce.backend.service;

import com.ecommerce.backend.entity.Products;
import com.ecommerce.backend.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;


@Service
public class ProductServiceImpl implements ProductService{

    @Autowired
    private ProductRepository productRepository;

//    @Autowired
//    private Products products;

    @Override
    public Products saveProducts(Products products) {
        return productRepository.save(products);
    }

    @Override
    public List<Products> getAll() {
        return productRepository.findAll();
    }

    @Override
    public Products getById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Products not found, please search correct one"));
    }

    @Override
    public Products updateProduct(Long id, Products updated) {
        Products p = productRepository.getById(id);
        p.setName(updated.getName());
        p.setDescription(updated.getDescription());
        p.setPrice(updated.getPrice());
        p.setImageUrl(updated.getImageUrl());
        p.setStock(updated.getStock());
        p.setCategory(updated.getCategory());
        return productRepository.save(p);
    }

    @Override
    public void deleteProduct(Long id) {
     productRepository.deleteById(id);
    }
}
