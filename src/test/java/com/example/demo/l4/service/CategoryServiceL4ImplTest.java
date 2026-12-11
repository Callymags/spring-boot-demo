package com.example.demo.l4.service;

import com.example.demo.l4.model.CategoryL4;
import com.example.demo.l4.repository.CategoryRepositoryL4;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

//STEP 1: SETUP
//STEP 2: TESTS FOR GET ALL CATEGORIES
//STEP 3: TESTS FOR GET CATEGORY BY ID
//STEP 4: TESTS FOR ADD CATEGORY

public class CategoryServiceL4ImplTest {

    private CategoryRepositoryL4 categoryRepositoryL4;
    private CategoryServiceL4Impl categoryServiceL4;

    @BeforeEach
    void setUp() {
        categoryRepositoryL4 = mock(CategoryRepositoryL4.class);
        categoryServiceL4 = new CategoryServiceL4Impl(categoryRepositoryL4);
    }

    @Test
    void getAllCategories_returnsAllCategories() {

        List<CategoryL4> categories = List.of(
                new CategoryL4(1L, "Travel", "Test"),
                new CategoryL4(2L, "Sport", "Sport Desc"),
                new CategoryL4(3L, "Food", "Food Desc")
        );

        when(categoryRepositoryL4.findAll()).thenReturn(categories);

        List<CategoryL4> result = categoryServiceL4.getAllCategories();

        assertEquals(3, result.size());
        assertEquals("Travel", result.get(0).getCategoryName());
        assertEquals("Sport", result.get(1).getCategoryName());
        assertEquals("Food", result.get(2).getCategoryName());

        verify(categoryRepositoryL4).findAll();
    }

    @Test
    void getCategoryById_returnsCategory_whenIdExists() {
        CategoryL4 category = new CategoryL4(1L, "Travel", "Travel Desc");
        when(categoryRepositoryL4.findById(1L)).thenReturn(Optional.of(category));

        Optional<CategoryL4> result = categoryServiceL4.getCategoryById(1L);

        assertTrue(result.isPresent());
        assertEquals(1L, result.get().getCategoryId());
        assertEquals("Travel", result.get().getCategoryName());
        assertEquals("Travel Desc", result.get().getCategoryDesc());
        verify(categoryRepositoryL4).findById(1L);
    }

    @Test
    void getCategoryById_returnsEmpty_whenIdDoesNotExist() {
        when(categoryRepositoryL4.findById(99L)).thenReturn(Optional.empty());
        Optional<CategoryL4> result = categoryServiceL4.getCategoryById(99L);

        assertTrue(result.isEmpty());
        verify(categoryRepositoryL4).findById(99L);
    }

    @Test
    void addCategory_returnsSavedCategory() {

        CategoryL4 category = new CategoryL4(null, "Music", "Music Desc");
        CategoryL4 savedCategory = new CategoryL4(4L, "Music", "Music Desc");

        when(categoryRepositoryL4.save(category)).thenReturn(savedCategory);

        CategoryL4 result = categoryServiceL4.addCategory(category);

        assertEquals(4L, result.getCategoryId());
        assertEquals("Music", result.getCategoryName());
        assertEquals("Music Desc", result.getCategoryDesc());

        verify(categoryRepositoryL4).save(category);
    }

    @Test
    void updateCategory_returnsUpdatedCategory_whenIdExists() {
        CategoryL4 existingCategory = new CategoryL4(1L, "Travel", "Travel Desc");
        CategoryL4 updatedCat = new CategoryL4(null, "Test", "Test Desc");

        when(categoryRepositoryL4.findById(1L)).thenReturn(Optional.of(existingCategory));
        when(categoryRepositoryL4.save(existingCategory)).thenReturn(existingCategory);

        CategoryL4 result = categoryServiceL4.updateCategory(1L, updatedCat);

        assertEquals(1L, result.getCategoryId());
        assertEquals("Test", result.getCategoryName());
        assertEquals("Test Desc", result.getCategoryDesc());

        verify(categoryRepositoryL4).findById(1L);
        verify(categoryRepositoryL4).save(existingCategory);
    }

    @Test
    void updateCategory_returnsNull_whenIdDoesNotExist() {
        CategoryL4 updatedCat = new CategoryL4(null, "Updated Travel", "Updated Travel Desc");
        when(categoryRepositoryL4.findById(99L)).thenReturn(Optional.empty());
        CategoryL4 result = categoryServiceL4.updateCategory(99L, updatedCat);
        assertNull(result);

        verify(categoryRepositoryL4).findById(99L);
        verify(categoryRepositoryL4, never()).save(any(CategoryL4.class));
    }

    @Test
    void patchCategory_updatesName_whenNameProvided() {
        CategoryL4 existingCategory = new CategoryL4(1L, "Travel", "Travel Desc");
        CategoryL4 updatedCat = new CategoryL4(null, "Test", null);

        when(categoryRepositoryL4.findById(1L)).thenReturn(Optional.of(existingCategory));
        when(categoryRepositoryL4.save(existingCategory)).thenReturn(existingCategory);

        CategoryL4 result = categoryServiceL4.patchCategory(1L, updatedCat);

        assertEquals(1L, result.getCategoryId());
        assertEquals("Test", result.getCategoryName());
        assertEquals("Travel Desc", result.getCategoryDesc());

        verify(categoryRepositoryL4).findById(1L);
        verify(categoryRepositoryL4).save(existingCategory);
    }

    @Test
    void patchCategory_updatesDesc_whenDescProvided() {
        CategoryL4 existingCategory = new CategoryL4(1L, "Travel", "Travel Desc");
        CategoryL4 updatedCat = new CategoryL4(null, null, "Updated Test Desc");

        when(categoryRepositoryL4.findById(1L)).thenReturn(Optional.of(existingCategory));
        when(categoryRepositoryL4.save(existingCategory)).thenReturn(existingCategory);

        CategoryL4 result = categoryServiceL4.patchCategory(1L, updatedCat);

        assertEquals(1L, result.getCategoryId());
        assertEquals("Travel", result.getCategoryName());
        assertEquals("Updated Test Desc", result.getCategoryDesc());

        verify(categoryRepositoryL4).findById(1L);
        verify(categoryRepositoryL4).save(existingCategory);
    }

    @Test
    void patchCategory_updatesBothFields_whenBothProvided() {
        CategoryL4 existingCategory = new CategoryL4(1L, "Travel", "Travel Desc");
        CategoryL4 updatedCat = new CategoryL4(null, "Test", "Test Desc");

        when(categoryRepositoryL4.findById(1L)).thenReturn(Optional.of(existingCategory));
        when(categoryRepositoryL4.save(existingCategory)).thenReturn(existingCategory);

        CategoryL4 result = categoryServiceL4.patchCategory(1L, updatedCat);

        assertEquals(1L, result.getCategoryId());
        assertEquals("Test", result.getCategoryName());
        assertEquals("Test Desc", result.getCategoryDesc());

        verify(categoryRepositoryL4).findById(1L);
        verify(categoryRepositoryL4).save(existingCategory);
    }

    @Test
    void patchCategory_returnsNull_whenIdDoesNotExist() {
        CategoryL4 updatedCat = new CategoryL4(null, "Test", null);

        when(categoryRepositoryL4.findById(99L)).thenReturn(Optional.empty());

        CategoryL4 result = categoryServiceL4.patchCategory(99L, updatedCat);

        assertNull(result);

        verify(categoryRepositoryL4).findById(99L);
        verify(categoryRepositoryL4, never()).save(any());
    }
}