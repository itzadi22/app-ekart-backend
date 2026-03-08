package com.ecommerce.backend.controller;

import com.ecommerce.backend.entity.Category;
import com.ecommerce.backend.service.CategoryServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryServiceImpl categoryService;

    //Get all categories List
    @GetMapping("/get")
    public ResponseEntity<?> getCategories() {
        List<Category> categories = categoryService.getAllCategories();
        if (categories.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Please add the Categories first");
        } else {
            return ResponseEntity
                    .ok(categoryService.getAllCategories());
        }
    }

    //Get all categories List by Id
    @GetMapping("/get/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable Long id) {
        try {
            Category category = categoryService.getCategoryById(id);
            return ResponseEntity.ok(category);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Category not found");
        }
    }


    //Add the Categories
    @PostMapping("/add")
    public ResponseEntity<?> addCategory(@RequestBody Category category) {
        List<Category> categories = categoryService.getAllCategories();

        if (category.getId() != null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Hey you cannot specify Id..!");
        }

        boolean exists = categories.stream()
                .anyMatch(c -> c.getName().equalsIgnoreCase(category.getName()));
        if (exists) {
            return ResponseEntity.status(HttpStatus.FOUND).body("Category " + category.getName() + " already Exists you cannot add");
        } else {
            Category categorySaved = categoryService.createCategory(category);
            return ResponseEntity.status(HttpStatus.CREATED).body(categorySaved);
        }
    }



    //update the categories
//    @PutMapping("/{id}")
//    public ResponseEntity<?> updateCategory(@PathVariable Long id, @RequestBody Category category){
//
//        try {
//            Category updated = categoryService.updateCategory(id, category);
//            return ResponseEntity.ok(updated);
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND)
//                    .body("Category "+ id +" not found");
//        }
//    }

    //update the categories
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCategory(
            @PathVariable Long id,
            @RequestBody Category category) {

        try {
            Category updated = categoryService.updateCategory(id, category);
            return ResponseEntity.ok(updated);

        } catch (RuntimeException ex) {

            if (ex.getMessage().equals("Category already exists")) {
                return ResponseEntity.status(HttpStatus.CONFLICT)   // 409
                        .body("Category already exists. Please use a different name.");
            }

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Category not found with ID: " + id);
        }
    }


    //delete the category by id
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCategoryById(@PathVariable Long id){

        try{
            categoryService.deleteCategory(id);
            return ResponseEntity.status(HttpStatus.OK).body("Category is deleted");
        }
        catch (RuntimeException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).
           body(id +" not found");
        }




    }
}
