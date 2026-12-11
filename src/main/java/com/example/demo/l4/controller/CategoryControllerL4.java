package com.example.demo.l4.controller;

// STEP 1: Create CategoryControllerL4 as REST controller
// STEP 2: Inject CategoryServiceL4 using constructor injection
// STEP 3: Create GET endpoint to retrieve all categories
// STEP 4: Create GET endpoint to retrieve category by id
// STEP 5: Create ADD endpoint to add category
// STEP 6: Create PUT endpoint to update category
// STEP 7: Create PATCH endpoint to partially update category

import com.example.demo.l4.model.CategoryL4;
import com.example.demo.l4.service.CategoryServiceL4;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class CategoryControllerL4 {

    private final CategoryServiceL4 categoryServiceL4;

    public CategoryControllerL4(CategoryServiceL4 categoryServiceL4) {
        this.categoryServiceL4 = categoryServiceL4;
    }

    @GetMapping("/api/public/l4/getCategories")
    public List<CategoryL4> getCategories() {
        return categoryServiceL4.getAllCategories();
    }

    @GetMapping("/api/public/l4/getCategory/{id}")
    public Optional<CategoryL4> getCategory(@PathVariable Long id) {
        return categoryServiceL4.getCategoryById(id);
    }

    @PostMapping("/api/public/l4/addCategory")
    public CategoryL4 addCategory(@RequestBody CategoryL4 category) {
        return categoryServiceL4.addCategory(category);
    }

    @PutMapping("/api/public/l4/updateCategory/{id}")
    public CategoryL4 updateCategory(@PathVariable Long id, @RequestBody CategoryL4 updatedCat){
        return categoryServiceL4.updateCategory(id, updatedCat);
    }

    @PatchMapping("/api/public/l4/patchCategory/{id}")
    public CategoryL4 patchCategory(@PathVariable Long id, @RequestBody CategoryL4 updatedCat) {
        return categoryServiceL4.patchCategory(id, updatedCat);
    }
}
