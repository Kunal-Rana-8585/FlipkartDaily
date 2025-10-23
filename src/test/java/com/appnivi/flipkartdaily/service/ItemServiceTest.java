package com.appnivi.flipkartdaily.service;

import com.appnivi.flipkartdaily.exception.InvalidRequestException;
import com.appnivi.flipkartdaily.exception.ItemAlreadyExistsException;
import com.appnivi.flipkartdaily.exception.ItemNotFoundException;
import com.appnivi.flipkartdaily.model.FilterCriteria;
import com.appnivi.flipkartdaily.model.Item;
import com.appnivi.flipkartdaily.model.SortCriteria;
import com.appnivi.flipkartdaily.serviceImpl.ItemServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for ItemService
 */
class ItemServiceTest {

    private ItemService itemService;

    @BeforeEach
    void setUp() {
        itemService = new ItemServiceImpl();
    }

    @Test
    void testAddItem_Success() {
        Item item = itemService.addItem("Amul", "Milk", 100);
        
        assertNotNull(item);
        assertEquals("Amul", item.getBrand());
        assertEquals("Milk", item.getCategory());
        assertEquals(100, item.getPrice());
        assertEquals(0, item.getQuantity());
    }

    @Test
    void testAddItem_DuplicateThrowsException() {
        itemService.addItem("Amul", "Milk", 100);
        
        assertThrows(ItemAlreadyExistsException.class, () -> {
            itemService.addItem("Amul", "Milk", 100);
        });
    }

    @Test
    void testAddItem_InvalidBrand() {
        assertThrows(InvalidRequestException.class, () -> {
            itemService.addItem(null, "Milk", 100);
        });
        
        assertThrows(InvalidRequestException.class, () -> {
            itemService.addItem("", "Milk", 100);
        });
    }

    @Test
    void testAddItem_InvalidCategory() {
        assertThrows(InvalidRequestException.class, () -> {
            itemService.addItem("Amul", null, 100);
        });
        
        assertThrows(InvalidRequestException.class, () -> {
            itemService.addItem("Amul", "", 100);
        });
    }

    @Test
    void testAddItem_InvalidPrice() {
        assertThrows(InvalidRequestException.class, () -> {
            itemService.addItem("Amul", "Milk", null);
        });
        
        assertThrows(InvalidRequestException.class, () -> {
            itemService.addItem("Amul", "Milk", 0);
        });
        
        assertThrows(InvalidRequestException.class, () -> {
            itemService.addItem("Amul", "Milk", -100);
        });
    }

    @Test
    void testAddInventory_Success() {
        itemService.addItem("Amul", "Milk", 100);
        Item item = itemService.addInventory("Amul", "Milk", 10);
        
        assertNotNull(item);
        assertEquals(10, item.getQuantity());
    }

    @Test
    void testAddInventory_Multiple() {
        itemService.addItem("Amul", "Milk", 100);
        itemService.addInventory("Amul", "Milk", 10);
        Item item = itemService.addInventory("Amul", "Milk", 5);
        
        assertEquals(15, item.getQuantity());
    }

    @Test
    void testAddInventory_ItemNotFound() {
        assertThrows(ItemNotFoundException.class, () -> {
            itemService.addInventory("Amul", "Milk", 10);
        });
    }

    @Test
    void testAddInventory_InvalidQuantity() {
        itemService.addItem("Amul", "Milk", 100);
        
        assertThrows(InvalidRequestException.class, () -> {
            itemService.addInventory("Amul", "Milk", null);
        });
        
        assertThrows(InvalidRequestException.class, () -> {
            itemService.addInventory("Amul", "Milk", -5);
        });
    }

    @Test
    void testSearchItems_ByBrand() {
        setupTestData();
        
        FilterCriteria filter = new FilterCriteria();
        filter.setBrands(Arrays.asList("Nestle"));
        
        List<Item> results = itemService.searchItems(filter, new SortCriteria());
        
        assertEquals(2, results.size());
        assertTrue(results.stream().allMatch(item -> item.getBrand().equals("Nestle")));
    }

    @Test
    void testSearchItems_ByCategory() {
        setupTestData();
        
        FilterCriteria filter = new FilterCriteria();
        filter.setCategories(Arrays.asList("Milk"));
        
        List<Item> results = itemService.searchItems(filter, new SortCriteria());
        
        assertEquals(2, results.size());
        assertTrue(results.stream().allMatch(item -> item.getCategory().equals("Milk")));
    }

    @Test
    void testSearchItems_ByPriceRange() {
        setupTestData();
        
        FilterCriteria filter = new FilterCriteria();
        filter.setPriceFrom(70);
        filter.setPriceTo(100);
        
        List<Item> results = itemService.searchItems(filter, new SortCriteria());
        
        assertEquals(2, results.size());
        assertTrue(results.stream().allMatch(item -> item.getPrice() >= 70 && item.getPrice() <= 100));
    }

    @Test
    void testSearchItems_ByPriceRangeFromOnly() {
        setupTestData();
        
        FilterCriteria filter = new FilterCriteria();
        filter.setPriceFrom(70);
        
        List<Item> results = itemService.searchItems(filter, new SortCriteria());
        
        assertEquals(2, results.size());
        assertTrue(results.stream().allMatch(item -> item.getPrice() >= 70));
    }

    @Test
    void testSearchItems_ByPriceRangeToOnly() {
        setupTestData();
        
        FilterCriteria filter = new FilterCriteria();
        filter.setPriceTo(60);
        
        List<Item> results = itemService.searchItems(filter, new SortCriteria());
        
        assertEquals(2, results.size());
        assertTrue(results.stream().allMatch(item -> item.getPrice() <= 60));
    }

    @Test
    void testSearchItems_MultipleBrands() {
        setupTestData();
        
        FilterCriteria filter = new FilterCriteria();
        filter.setBrands(Arrays.asList("Amul", "Nestle"));
        
        List<Item> results = itemService.searchItems(filter, new SortCriteria());
        
        assertEquals(4, results.size());
    }

    @Test
    void testSearchItems_MultipleCategories() {
        setupTestData();
        
        FilterCriteria filter = new FilterCriteria();
        filter.setCategories(Arrays.asList("Milk", "Curd"));
        
        List<Item> results = itemService.searchItems(filter, new SortCriteria());
        
        assertEquals(4, results.size());
    }

    @Test
    void testSearchItems_CombinedFilters() {
        setupTestData();
        
        FilterCriteria filter = new FilterCriteria();
        filter.setCategories(Arrays.asList("Milk"));
        filter.setPriceFrom(70);
        filter.setPriceTo(100);
        
        List<Item> results = itemService.searchItems(filter, new SortCriteria());
        
        assertEquals(1, results.size());
        assertEquals("Amul", results.get(0).getBrand());
        assertEquals("Milk", results.get(0).getCategory());
    }

    @Test
    void testSearchItems_SortByPriceAsc() {
        setupTestData();
        
        FilterCriteria filter = new FilterCriteria();
        filter.setCategories(Arrays.asList("Milk"));
        
        SortCriteria sort = new SortCriteria(SortCriteria.SortBy.PRICE, SortCriteria.SortOrder.ASC);
        List<Item> results = itemService.searchItems(filter, sort);
        
        assertEquals(2, results.size());
        assertEquals(60, results.get(0).getPrice()); // Nestle Milk
        assertEquals(100, results.get(1).getPrice()); // Amul Milk
    }

    @Test
    void testSearchItems_SortByPriceDesc() {
        setupTestData();
        
        FilterCriteria filter = new FilterCriteria();
        filter.setCategories(Arrays.asList("Milk"));
        
        SortCriteria sort = new SortCriteria(SortCriteria.SortBy.PRICE, SortCriteria.SortOrder.DESC);
        List<Item> results = itemService.searchItems(filter, sort);
        
        assertEquals(2, results.size());
        assertEquals(100, results.get(0).getPrice()); // Amul Milk
        assertEquals(60, results.get(1).getPrice()); // Nestle Milk
    }

    @Test
    void testSearchItems_SortByQuantityAsc() {
        setupTestData();
        
        FilterCriteria filter = new FilterCriteria();
        filter.setCategories(Arrays.asList("Milk"));
        
        SortCriteria sort = new SortCriteria(SortCriteria.SortBy.QUANTITY, SortCriteria.SortOrder.ASC);
        List<Item> results = itemService.searchItems(filter, sort);
        
        assertEquals(2, results.size());
        assertEquals(5, results.get(0).getQuantity()); // Nestle Milk
        assertEquals(20, results.get(1).getQuantity()); // Amul Milk
    }

    @Test
    void testSearchItems_SortByQuantityDesc() {
        setupTestData();
        
        FilterCriteria filter = new FilterCriteria();
        filter.setCategories(Arrays.asList("Milk"));
        
        SortCriteria sort = new SortCriteria(SortCriteria.SortBy.QUANTITY, SortCriteria.SortOrder.DESC);
        List<Item> results = itemService.searchItems(filter, sort);
        
        assertEquals(2, results.size());
        assertEquals(20, results.get(0).getQuantity()); // Amul Milk
        assertEquals(5, results.get(1).getQuantity()); // Nestle Milk
    }

    @Test
    void testGetAllItems() {
        setupTestData();
        
        Map<String, Item> items = itemService.getAllItems();
        
        assertEquals(4, items.size());
    }

    @Test
    void testGetInventorySummary() {
        setupTestData();
        
        Map<String, Map<String, Integer>> summary = itemService.getInventorySummary();
        
        assertEquals(2, summary.size());
        assertTrue(summary.containsKey("Amul"));
        assertTrue(summary.containsKey("Nestle"));
        assertEquals(20, summary.get("Amul").get("Milk"));
        assertEquals(5, summary.get("Amul").get("Curd"));
        assertEquals(5, summary.get("Nestle").get("Milk"));
        assertEquals(10, summary.get("Nestle").get("Curd"));
    }

    @Test
    void testClearInventory() {
        setupTestData();
        
        assertEquals(4, itemService.getAllItems().size());
        
        itemService.clearInventory();
        
        assertEquals(0, itemService.getAllItems().size());
    }

    @Test
    void testSearchItems_NoResults() {
        setupTestData();
        
        FilterCriteria filter = new FilterCriteria();
        filter.setBrands(Arrays.asList("NonExistentBrand"));
        
        List<Item> results = itemService.searchItems(filter, new SortCriteria());
        
        assertEquals(0, results.size());
    }

    @Test
    void testSearchItems_NullFilters() {
        setupTestData();
        
        List<Item> results = itemService.searchItems(null, null);
        
        assertEquals(4, results.size());
    }

    private void setupTestData() {
        itemService.clearInventory();
        
        // Add items
        itemService.addItem("Amul", "Milk", 100);
        itemService.addItem("Amul", "Curd", 50);
        itemService.addItem("Nestle", "Milk", 60);
        itemService.addItem("Nestle", "Curd", 90);
        
        // Add inventory
        itemService.addInventory("Amul", "Milk", 10);
        itemService.addInventory("Nestle", "Milk", 5);
        itemService.addInventory("Nestle", "Curd", 10);
        itemService.addInventory("Amul", "Milk", 10);
        itemService.addInventory("Amul", "Curd", 5);
    }
}

