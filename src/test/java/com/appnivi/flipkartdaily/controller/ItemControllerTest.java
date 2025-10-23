package com.appnivi.flipkartdaily.controller;

import com.appnivi.flipkartdaily.model.FilterCriteria;
import com.appnivi.flipkartdaily.model.SortCriteria;
import com.appnivi.flipkartdaily.request.AddInventoryRequest;
import com.appnivi.flipkartdaily.request.AddItemRequest;
import com.appnivi.flipkartdaily.request.SearchItemRequest;
import com.appnivi.flipkartdaily.service.ItemService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Integration tests for ItemController
 */
@SpringBootTest
@AutoConfigureMockMvc
class ItemControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ItemService itemService;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        itemService.clearInventory();
    }

    @Test
    void testAddItem_Success() throws Exception {
        AddItemRequest request = new AddItemRequest("Amul", "Milk", 100);

        mockMvc.perform(post("/api/items")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.brand").value("Amul"))
                .andExpect(jsonPath("$.data.category").value("Milk"))
                .andExpect(jsonPath("$.data.price").value(100))
                .andExpect(jsonPath("$.data.quantity").value(0));
    }

    @Test
    void testAddItem_Duplicate() throws Exception {
        AddItemRequest request = new AddItemRequest("Amul", "Milk", 100);
        
        // Add first time
        mockMvc.perform(post("/api/items")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated());

        // Try to add again - should fail
        mockMvc.perform(post("/api/items")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.success").value(false));
    }

    @Test
    void testAddInventory_Success() throws Exception {
        // First add item
        itemService.addItem("Amul", "Milk", 100);

        AddInventoryRequest request = new AddInventoryRequest("Amul", "Milk", 10);

        mockMvc.perform(post("/api/items/inventory")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.quantity").value(10));
    }

    @Test
    void testAddInventory_ItemNotFound() throws Exception {
        AddInventoryRequest request = new AddInventoryRequest("Amul", "Milk", 10);

        mockMvc.perform(post("/api/items/inventory")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false));
    }

    @Test
    void testSearchItems_ByBrand() throws Exception {
        setupTestData();

        FilterCriteria filter = new FilterCriteria();
        filter.setBrands(Arrays.asList("Nestle"));
        SearchItemRequest request = new SearchItemRequest(filter, new SortCriteria());

        mockMvc.perform(post("/api/items/search")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.length()").value(2));
    }

    @Test
    void testSearchItems_ByCategory() throws Exception {
        setupTestData();

        FilterCriteria filter = new FilterCriteria();
        filter.setCategories(Arrays.asList("Milk"));
        SearchItemRequest request = new SearchItemRequest(filter, new SortCriteria());

        mockMvc.perform(post("/api/items/search")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.length()").value(2));
    }

    @Test
    void testSearchItems_WithSort() throws Exception {
        setupTestData();

        FilterCriteria filter = new FilterCriteria();
        filter.setCategories(Arrays.asList("Milk"));
        SortCriteria sort = new SortCriteria(SortCriteria.SortBy.PRICE, SortCriteria.SortOrder.DESC);
        SearchItemRequest request = new SearchItemRequest(filter, sort);

        mockMvc.perform(post("/api/items/search")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data[0].brand").value("Amul"))
                .andExpect(jsonPath("$.data[1].brand").value("Nestle"));
    }

    @Test
    void testGetAllItems() throws Exception {
        setupTestData();

        mockMvc.perform(get("/api/items"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.length()").value(4));
    }

    @Test
    void testGetInventorySummary() throws Exception {
        setupTestData();

        mockMvc.perform(get("/api/items/summary"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.Amul.Milk").value(20))
                .andExpect(jsonPath("$.data.Nestle.Milk").value(5));
    }

    @Test
    void testClearInventory() throws Exception {
        setupTestData();

        mockMvc.perform(delete("/api/items"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));

        // Verify inventory is empty
        mockMvc.perform(get("/api/items"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.length()").value(0));
    }

    private void setupTestData() {
        itemService.addItem("Amul", "Milk", 100);
        itemService.addItem("Amul", "Curd", 50);
        itemService.addItem("Nestle", "Milk", 60);
        itemService.addItem("Nestle", "Curd", 90);
        
        itemService.addInventory("Amul", "Milk", 10);
        itemService.addInventory("Nestle", "Milk", 5);
        itemService.addInventory("Nestle", "Curd", 10);
        itemService.addInventory("Amul", "Milk", 10);
        itemService.addInventory("Amul", "Curd", 5);
    }
}

