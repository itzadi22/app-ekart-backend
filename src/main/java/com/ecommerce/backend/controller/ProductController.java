package com.ecommerce.backend.controller;

import com.ecommerce.backend.entity.Category;
import com.ecommerce.backend.entity.Products;
import com.ecommerce.backend.service.CategoryService;
import com.ecommerce.backend.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
//@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    //Adding the Product
    @PostMapping("/add")
    public ResponseEntity<Products> createProduct(@RequestBody Products products) {

        Long categoryId = products.getCategory().getId();
        Category category = categoryService.getCategoryById(categoryId);

        products.setCategory(category);

        Products savedProducts = productService.saveProducts(products);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProducts);

    }






}
