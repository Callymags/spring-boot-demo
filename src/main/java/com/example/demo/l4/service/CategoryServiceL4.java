package com.example.demo.l4.service;

// STEP 1: Create CategoryServiceL4 interface
// STEP 2: Define getCategoryById method
// STEP 3: Define getAllCategories method
// STEP 4: Define addCategory method
// STEP 5: Define updateCategory method
// STEP 6: Define patchCategory method

import com.example.demo.l4.model.CategoryL4;

import java.util.List;
import java.util.Optional;

public interface CategoryServiceL4 {

    Optional<CategoryL4> getCategoryById(Long id);

    List<CategoryL4> getAllCategories();

    CategoryL4 addCategory(CategoryL4 category);

    CategoryL4 updateCategory(Long id, CategoryL4 updatedCat);

    CategoryL4 patchCategory(Long id, CategoryL4 updatedCat);
}
