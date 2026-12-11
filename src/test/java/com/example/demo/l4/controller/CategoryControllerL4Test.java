package com.example.demo.l4.controller;

import com.example.demo.l4.model.CategoryL4;
import com.example.demo.l4.service.CategoryServiceL4;
import org.junit.jupiter.api.Test;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

//STEP 1: SETUP
//STEP 2: TESTS FOR GET ALL CATEGORIES
//STEP 3: TESTS FOR GET CATEGORY BY ID
//STEP 4: TESTS FOR ADD CATEGORY
//STEP 5: TESTS FOR UPDATE CATEGORY

@WebMvcTest(CategoryControllerL4.class)
public class CategoryControllerL4Test {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CategoryServiceL4 categoryServiceL4;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllCategories_returnsAllCategories() throws Exception {

        List<CategoryL4> categories = List.of(
                new CategoryL4(1L, "Travel", "Test"),
                new CategoryL4(2L, "Sport", "Sport Desc"),
                new CategoryL4(3L, "Food", "Food Desc")
        );

        when(categoryServiceL4.getAllCategories()).thenReturn(categories);

        mockMvc.perform(get("/api/public/l4/getCategories"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(3))
                .andExpect(jsonPath("$[0].categoryName").value("Travel"))
                .andExpect(jsonPath("$[1].categoryName").value("Sport"))
                .andExpect(jsonPath("$[2].categoryName").value("Food"));
    }

    @Test
    void getCategory_returnsCategory_whenIdExists() throws Exception {

        CategoryL4 category =
                new CategoryL4(1L, "Travel", "Travel Desc");

        when(categoryServiceL4.getCategoryById(1L))
                .thenReturn(Optional.of(category));

        mockMvc.perform(get("/api/public/l4/getCategory/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.categoryId").value(1L))
                .andExpect(jsonPath("$.categoryName").value("Travel"))
                .andExpect(jsonPath("$.categoryDesc").value("Travel Desc"));
    }

    @Test
    void getCategory_returnsEmpty_whenIdDoesNotExist() throws Exception {

        when(categoryServiceL4.getCategoryById(99L))
                .thenReturn(Optional.empty());

        mockMvc.perform(get("/api/public/l4/getCategory/{id}", 99L))
                .andExpect(status().isOk())
                .andExpect(content().string("null"));
    }

    @Test
    void addCategory_returnsSavedCategory_whenValidCategoryProvided() throws Exception {

        CategoryL4 category = new CategoryL4(null, "Music", "Music Desc");
        CategoryL4 savedCategory = new CategoryL4(4L, "Music", "Music Desc");

        when(categoryServiceL4.addCategory(any(CategoryL4.class)))
                .thenReturn(savedCategory);

        mockMvc.perform(post("/api/public/l4/addCategory")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(category)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.categoryId").value(4L))
                .andExpect(jsonPath("$.categoryName").value("Music"))
                .andExpect(jsonPath("$.categoryDesc").value("Music Desc"));
    }

    @Test
    void updateCategory_returnsUpdatedCategory_whenIdExists() throws Exception {
        CategoryL4 updatedCat = new CategoryL4(null, "Updated Travel", "Updated Travel Desc");
        CategoryL4 savedCategory = new CategoryL4(1L, "Updated Travel", "Updated Travel Desc");
        when(categoryServiceL4.updateCategory(eq(1L), any(CategoryL4.class))).thenReturn(savedCategory);

        mockMvc.perform(put("/api/public/l4/updateCategory/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedCat)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.categoryId").value(1L))
                .andExpect(jsonPath("$.categoryName").value("Updated Travel"))
                .andExpect(jsonPath("$.categoryDesc").value("Updated Travel Desc"));
    }

    @Test
    void updateCategory_returnsEmpty_whenIdDoesNotExist() throws Exception {
        CategoryL4 updatedCat = new CategoryL4(null, "Updated Travel", "Updated Travel Desc");
        when(categoryServiceL4.updateCategory(eq(99L), any(CategoryL4.class))).thenReturn(null);

        mockMvc.perform(put("/api/public/l4/updateCategory/{id}", 99L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedCat)))
                .andExpect(status().isOk())
                .andExpect(content().string(""));
    }

    @Test
    void patchCategory_updatesName_whenNameProvided() throws Exception {
        CategoryL4 updatedCat = new CategoryL4(null, "Test", null);
        CategoryL4 savedCategory = new CategoryL4(1L, "Test", "Travel Desc");

        when(categoryServiceL4.patchCategory(eq(1L), any(CategoryL4.class))).thenReturn(savedCategory);

        mockMvc.perform(patch("/api/public/l4/patchCategory/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedCat)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.categoryId").value(1L))
                .andExpect(jsonPath("$.categoryName").value("Test"))
                .andExpect(jsonPath("$.categoryDesc").value("Travel Desc"));
    }

    @Test
    void patchCategory_updatesDesc_whenDescProvided() throws Exception {
        CategoryL4 updatedCat = new CategoryL4(null, null, "Updated Test Desc");
        CategoryL4 savedCategory = new CategoryL4(1L, "Travel", "Updated Test Desc");

        when(categoryServiceL4.patchCategory(eq(1L), any(CategoryL4.class))).thenReturn(savedCategory);

        mockMvc.perform(patch("/api/public/l4/patchCategory/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedCat)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.categoryId").value(1L))
                .andExpect(jsonPath("$.categoryName").value("Travel"))
                .andExpect(jsonPath("$.categoryDesc").value("Updated Test Desc"));
    }

    @Test
    void patchCategory_returnsEmpty_whenIdDoesNotExist() throws Exception {
        CategoryL4 updatedCat = new CategoryL4(null, "Test", null);

        when(categoryServiceL4.patchCategory(eq(99L), any(CategoryL4.class))).thenReturn(null);

        mockMvc.perform(patch("/api/public/l4/patchCategory/{id}", 99L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedCat)))
                .andExpect(status().isOk())
                .andExpect(content().string(""));
    }
}