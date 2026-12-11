package com.example.demo.l4.repository;

import com.example.demo.l4.model.CategoryL4;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

//STEP 1: SETUP
//STEP 2: TESTS FOR GET ALL CATEGORIES
//STEP 3: TESTS FOR GET CATEGORY BY ID
//STEP 4: TESTS FOR SAVE CATEGORY
//STEP 5: TESTS FOR UPDATE CATEGORY

@DataJpaTest
@TestPropertySource(properties = {
        "spring.sql.init.mode=never",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
public class CategoryRepositoryL4Test {

    @Autowired
    private CategoryRepositoryL4 categoryRepositoryL4;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void findAll_returnsAllCategories() {

        CategoryL4 category1 = new CategoryL4(null, "Travel", "Test");
        CategoryL4 category2 = new CategoryL4(null, "Sport", "Sport Desc");
        CategoryL4 category3 = new CategoryL4(null, "Food", "Food Desc");

        categoryRepositoryL4.save(category1);
        categoryRepositoryL4.save(category2);
        categoryRepositoryL4.save(category3);

        List<CategoryL4> result = categoryRepositoryL4.findAll();

        assertEquals(3, result.size());
        assertTrue(result.stream()
                .anyMatch(category -> category.getCategoryName().equals("Travel")));
        assertTrue(result.stream()
                .anyMatch(category -> category.getCategoryName().equals("Sport")));
        assertTrue(result.stream()
                .anyMatch(category -> category.getCategoryName().equals("Food")));
    }

    @Test
    void findById_returnsCategory_whenIdExists() {

        CategoryL4 category =
                new CategoryL4(null, "Travel", "Travel Desc");

        CategoryL4 savedCategory =
                categoryRepositoryL4.save(category);

        Optional<CategoryL4> result =
                categoryRepositoryL4.findById(savedCategory.getCategoryId());

        assertTrue(result.isPresent());
        assertEquals(savedCategory.getCategoryId(), result.get().getCategoryId());
        assertEquals("Travel", result.get().getCategoryName());
        assertEquals("Travel Desc", result.get().getCategoryDesc());
    }

    @Test
    void findById_returnsEmpty_whenIdDoesNotExist() {

        Optional<CategoryL4> result =
                categoryRepositoryL4.findById(99L);

        assertTrue(result.isEmpty());
    }

    @Test
    void save_returnsSavedCategory_withGeneratedId() {

        CategoryL4 category = new CategoryL4(null, "Music", "Music Desc");

        CategoryL4 savedCategory = categoryRepositoryL4.saveAndFlush(category);

        assertNotNull(savedCategory.getCategoryId());
        assertEquals("Music", savedCategory.getCategoryName());
        assertEquals("Music Desc", savedCategory.getCategoryDesc());

        assertTrue(categoryRepositoryL4.existsById(savedCategory.getCategoryId()));
    }

    @Test
    void save_updatesExistingCategory_whenIdExists() {
        CategoryL4 category = new CategoryL4(null, "Travel", "Travel Desc");
        CategoryL4 savedCategory = categoryRepositoryL4.saveAndFlush(category);
        Long id = savedCategory.getCategoryId();
        savedCategory.setCategoryName("Test");
        savedCategory.setCategoryDesc("Test Desc");

        categoryRepositoryL4.saveAndFlush(savedCategory);
        entityManager.clear();
        Optional<CategoryL4> result = categoryRepositoryL4.findById(id);

        assertTrue(result.isPresent());
        assertEquals(id, result.get().getCategoryId());
        assertEquals("Test", result.get().getCategoryName());
        assertEquals("Test Desc", result.get().getCategoryDesc());

        assertEquals(1, categoryRepositoryL4.count());
    }

    @Test
    void save_updatesNameAndRetainsDesc_whenPartiallyUpdated() {
        CategoryL4 category = new CategoryL4(null, "Travel", "Travel Desc");
        CategoryL4 savedCategory = categoryRepositoryL4.saveAndFlush(category);

        Long id = savedCategory.getCategoryId();
        savedCategory.setCategoryName("Test");

        categoryRepositoryL4.saveAndFlush(savedCategory);
        entityManager.clear();

        Optional<CategoryL4> result = categoryRepositoryL4.findById(id);

        assertTrue(result.isPresent());
        assertEquals(id, result.get().getCategoryId());
        assertEquals("Test", result.get().getCategoryName());
        assertEquals("Travel Desc", result.get().getCategoryDesc());
        assertEquals(1, categoryRepositoryL4.count());
    }
}