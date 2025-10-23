package com.appnivi.flipkartdaily;

import com.appnivi.flipkartdaily.model.FilterCriteria;
import com.appnivi.flipkartdaily.model.Item;
import com.appnivi.flipkartdaily.model.SortCriteria;
import com.appnivi.flipkartdaily.service.ItemService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Component
public class DemoRunner implements CommandLineRunner {

    private final ItemService itemService;

    public DemoRunner(ItemService itemService) {
        this.itemService = itemService;
    }

    @Override
    public void run(String... args) {
        System.out.println("\n========================================");
        System.out.println("FLIPKART DAILY - DEMO EXECUTION");
        System.out.println("========================================\n");

        try {
            // Test Case 1: Add Items
            System.out.println("--- Adding Items to Catalog ---");
            addItem("Amul", "Milk", 100);
            addItem("Amul", "Curd", 50);
            addItem("Nestle", "Milk", 60);
            addItem("Nestle", "Curd", 90);
            System.out.println();

            // Test Case 2: Add Inventory
            System.out.println("--- Adding Inventory ---");
            addInventory("Amul", "Milk", 10);
            addInventory("Nestle", "Milk", 5);
            addInventory("Nestle", "Curd", 10);
            addInventory("Amul", "Milk", 10); // Adding more to existing
            addInventory("Amul", "Curd", 5);
            System.out.println();

            // Print Inventory Summary
            printInventorySummary();

            // Test Case 3: Search by Brand
            System.out.println("\n--- SearchItems(\"brand\"=[\"Nestle\"]) ---");
            searchByBrand(Arrays.asList("Nestle"));

            // Test Case 4: Search by Category
            System.out.println("\n--- SearchItems(\"category\"=[\"Milk\"]) ---");
            searchByCategory(Arrays.asList("Milk"));

            // Test Case 5: Search by Category with Price DESC
            System.out.println("\n--- SearchItems(\"category\"=[\"Milk\"], Order_By=[Price,desc]) ---");
            searchByCategoryWithSort(Arrays.asList("Milk"), SortCriteria.SortBy.PRICE, SortCriteria.SortOrder.DESC);

            // Test Case 6: Search by Price Range
            System.out.println("\n--- SearchItems(\"price\"=[70, 100]) ---");
            searchByPriceRange(70, 100);

            // Test Case 7: Search by Category and Price Range
            System.out.println("\n--- SearchItems([\"category\"=[\"Milk\"], \"price\"=[70, 100]], Order_By=[Price,desc]) ---");
            searchByCategoryAndPriceRange(Arrays.asList("Milk"), 70, 100, SortCriteria.SortBy.PRICE, SortCriteria.SortOrder.DESC);

            // Test Case 8: Search with Quantity Sort
            System.out.println("\n--- SearchItems(\"category\"=[\"Milk\"], Order_By=[ItemQty, asc]) ---");
            searchByCategoryWithSort(Arrays.asList("Milk"), SortCriteria.SortBy.QUANTITY, SortCriteria.SortOrder.ASC);

            // Test Case 9: Multiple Brands
            System.out.println("\n--- SearchItems(\"brand\"=[\"Amul\", \"Nestle\"]) ---");
            searchByBrand(Arrays.asList("Amul", "Nestle"));

            // Test Case 10: Multiple Categories
            System.out.println("\n--- SearchItems(\"category\"=[\"Milk\", \"Curd\"]) ---");
            searchByCategory(Arrays.asList("Milk", "Curd"));

            System.out.println("\n========================================");
            System.out.println("DEMO EXECUTION COMPLETED SUCCESSFULLY");
            System.out.println("========================================\n");

        } catch (Exception e) {
            System.err.println("Error during demo execution: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void addItem(String brand, String category, Integer price) {
        try {
            itemService.addItem(brand, category, price);
            System.out.println("AddItem(" + brand + ", " + category + ", " + price + ")");
        } catch (Exception e) {
            System.err.println("Failed to add item: " + e.getMessage());
        }
    }

    private void addInventory(String brand, String category, Integer quantity) {
        try {
            itemService.addInventory(brand, category, quantity);
            System.out.println("AddInventory(" + brand + ", " + category + ", " + quantity + ")");
        } catch (Exception e) {
            System.err.println("Failed to add inventory: " + e.getMessage());
        }
    }

    private void printInventorySummary() {
        System.out.println("\n--- Inventory Summary ---");
        Map<String, Map<String, Integer>> summary = itemService.getInventorySummary();
        for (String brand : summary.keySet()) {
            for (String category : summary.get(brand).keySet()) {
                System.out.println(brand + " -> " + category + " -> " + summary.get(brand).get(category));
            }
        }
    }

    private void searchByBrand(List<String> brands) {
        FilterCriteria filter = new FilterCriteria();
        filter.setBrands(brands);
        
        List<Item> results = itemService.searchItems(filter, new SortCriteria());
        printResults(results);
    }

    private void searchByCategory(List<String> categories) {
        FilterCriteria filter = new FilterCriteria();
        filter.setCategories(categories);
        
        List<Item> results = itemService.searchItems(filter, new SortCriteria());
        printResults(results);
    }

    private void searchByCategoryWithSort(List<String> categories, SortCriteria.SortBy sortBy, SortCriteria.SortOrder sortOrder) {
        FilterCriteria filter = new FilterCriteria();
        filter.setCategories(categories);
        
        SortCriteria sort = new SortCriteria(sortBy, sortOrder);
        List<Item> results = itemService.searchItems(filter, sort);
        printResults(results);
    }

    private void searchByPriceRange(Integer from, Integer to) {
        FilterCriteria filter = new FilterCriteria();
        filter.setPriceFrom(from);
        filter.setPriceTo(to);
        
        List<Item> results = itemService.searchItems(filter, new SortCriteria());
        printResults(results);
    }

    private void searchByCategoryAndPriceRange(List<String> categories, Integer from, Integer to, 
                                               SortCriteria.SortBy sortBy, SortCriteria.SortOrder sortOrder) {
        FilterCriteria filter = new FilterCriteria();
        filter.setCategories(categories);
        filter.setPriceFrom(from);
        filter.setPriceTo(to);
        
        SortCriteria sort = new SortCriteria(sortBy, sortOrder);
        List<Item> results = itemService.searchItems(filter, sort);
        printResults(results);
    }

    private void printResults(List<Item> items) {
        if (items.isEmpty()) {
            System.out.println("No items found.");
        } else {
            for (Item item : items) {
                System.out.println(item.toString());
            }
        }
    }
}

