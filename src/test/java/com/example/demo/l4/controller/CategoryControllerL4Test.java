package com.example.demo.l4.controller;

import com.example.demo.l4.model.CategoryL4;
import com.example.demo.l4.service.CategoryServiceL4;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

//STEP 1: SETUP
//STEP 2: TESTS FOR GET ALL CATEGORIES
//STEP 3: TESTS FOR GET CATEGORY BY ID

@WebMvcTest(CategoryControllerL4.class)
public class CategoryControllerL4Test {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CategoryServiceL4 categoryServiceL4;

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
}