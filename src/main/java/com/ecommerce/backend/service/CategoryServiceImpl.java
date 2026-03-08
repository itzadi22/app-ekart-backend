package com.ecommerce.backend.service;

import com.ecommerce.backend.entity.Category;
import com.ecommerce.backend.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService{

   @Autowired
  private CategoryRepository categoryRepository;


    @Override
    public Category createCategory(Category category) {
       return categoryRepository.save(category);
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(()->new RuntimeException("cannot find category") );
    }

    @Override
    public Category updateCategory(Long id, Category category) {
      Category existing= getCategoryById(id);

        if (categoryRepository.existsByName(category.getName()) &&
                !existing.getName().equalsIgnoreCase(category.getName())) {
            throw new RuntimeException("Category already exists");
        }
      existing.setName(category.getName());
      return categoryRepository.save(existing);
    }

    @Override
    public void deleteCategory(Long id) {
if(!categoryRepository.existsById(id)){
    throw new RuntimeException("Category not found");
}
categoryRepository.deleteById(id);
    }
}
