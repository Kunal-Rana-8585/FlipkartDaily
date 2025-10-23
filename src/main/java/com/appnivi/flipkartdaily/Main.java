package com.appnivi.flipkartdaily;

import com.appnivi.flipkartdaily.model.FilterCriteria;
import com.appnivi.flipkartdaily.model.Item;
import com.appnivi.flipkartdaily.model.SortCriteria;
import com.appnivi.flipkartdaily.serviceImpl.ItemServiceImpl;

import java.util.Arrays;
import java.util.List;
import java.util.Map;


public class Main {

    public static void main(String[] args) {
        ItemServiceImpl service = new ItemServiceImpl();

        System.out.println("========================================");
        System.out.println("FLIPKART DAILY - STANDALONE DEMO");
        System.out.println("========================================\n");

        // Test Case 1: Add Items
        System.out.println("--- Adding Items to Catalog ---");
        service.addItem("Amul", "Milk", 100);
        System.out.println("AddItem(Amul, Milk, 100)");
        
        service.addItem("Amul", "Curd", 50);
        System.out.println("AddItem(Amul, Curd, 50)");
        
        service.addItem("Nestle", "Milk", 60);
        System.out.println("AddItem(Nestle, Milk, 60)");
        
        service.addItem("Nestle", "Curd", 90);
        System.out.println("AddItem(Nestle, Curd, 90)");
        System.out.println();

        // Test Case 2: Add Inventory
        System.out.println("--- Adding Inventory ---");
        service.addInventory("Amul", "Milk", 10);
        System.out.println("AddInventory(Amul, Milk, 10)");
        
        service.addInventory("Nestle", "Milk", 5);
        System.out.println("AddInventory(Nestle, Milk, 5)");
        
        service.addInventory("Nestle", "Curd", 10);
        System.out.println("AddInventory(Nestle, Curd, 10)");
        
        service.addInventory("Amul", "Milk", 10);
        System.out.println("AddInventory(Amul, Milk, 10)");
        
        service.addInventory("Amul", "Curd", 5);
        System.out.println("AddInventory(Amul, Curd, 5)");
        System.out.println();

        // Print Inventory Summary
        printInventorySummary(service);

        // Test Case 3: Search by Brand
        System.out.println("\n--- SearchItems(\"brand\"=[\"Nestle\"]) ---");
        FilterCriteria filter1 = new FilterCriteria();
        filter1.setBrands(Arrays.asList("Nestle"));
        List<Item> results1 = service.searchItems(filter1, new SortCriteria());
        printResults(results1);

        // Test Case 4: Search by Category
        System.out.println("\n--- SearchItems(\"category\"=[\"Milk\"]) ---");
        FilterCriteria filter2 = new FilterCriteria();
        filter2.setCategories(Arrays.asList("Milk"));
        List<Item> results2 = service.searchItems(filter2, new SortCriteria());
        printResults(results2);

        // Test Case 5: Search by Category with Price DESC
        System.out.println("\n--- SearchItems(\"category\"=[\"Milk\"], Order_By=[Price,desc]) ---");
        FilterCriteria filter3 = new FilterCriteria();
        filter3.setCategories(Arrays.asList("Milk"));
        SortCriteria sort1 = new SortCriteria(SortCriteria.SortBy.PRICE, SortCriteria.SortOrder.DESC);
        List<Item> results3 = service.searchItems(filter3, sort1);
        printResults(results3);

        // Test Case 6: Search by Price Range
        System.out.println("\n--- SearchItems(\"price\"=[70, 100]) ---");
        FilterCriteria filter4 = new FilterCriteria();
        filter4.setPriceFrom(70);
        filter4.setPriceTo(100);
        List<Item> results4 = service.searchItems(filter4, new SortCriteria());
        printResults(results4);

        // Test Case 7: Search by Category and Price Range with Sort
        System.out.println("\n--- SearchItems([\"category\"=[\"Milk\"], \"price\"=[70, 100]], Order_By=[Price,desc]) ---");
        FilterCriteria filter5 = new FilterCriteria();
        filter5.setCategories(Arrays.asList("Milk"));
        filter5.setPriceFrom(70);
        filter5.setPriceTo(100);
        SortCriteria sort2 = new SortCriteria(SortCriteria.SortBy.PRICE, SortCriteria.SortOrder.DESC);
        List<Item> results5 = service.searchItems(filter5, sort2);
        printResults(results5);

        // Test Case 8: Search with Quantity Sort
        System.out.println("\n--- SearchItems(\"category\"=[\"Milk\"], Order_By=[ItemQty, asc]) ---");
        FilterCriteria filter6 = new FilterCriteria();
        filter6.setCategories(Arrays.asList("Milk"));
        SortCriteria sort3 = new SortCriteria(SortCriteria.SortBy.QUANTITY, SortCriteria.SortOrder.ASC);
        List<Item> results6 = service.searchItems(filter6, sort3);
        printResults(results6);

        // Test Case 9: Multiple Brands
        System.out.println("\n--- SearchItems(\"brand\"=[\"Amul\", \"Nestle\"]) ---");
        FilterCriteria filter7 = new FilterCriteria();
        filter7.setBrands(Arrays.asList("Amul", "Nestle"));
        List<Item> results7 = service.searchItems(filter7, new SortCriteria());
        printResults(results7);

        // Test Case 10: Multiple Categories
        System.out.println("\n--- SearchItems(\"category\"=[\"Milk\", \"Curd\"]) ---");
        FilterCriteria filter8 = new FilterCriteria();
        filter8.setCategories(Arrays.asList("Milk", "Curd"));
        List<Item> results8 = service.searchItems(filter8, new SortCriteria());
        printResults(results8);

        System.out.println("\n========================================");
        System.out.println("DEMO EXECUTION COMPLETED SUCCESSFULLY");
        System.out.println("========================================\n");
    }

    private static void printInventorySummary(ItemServiceImpl service) {
        System.out.println("\n--- Inventory Summary ---");
        Map<String, Map<String, Integer>> summary = service.getInventorySummary();
        for (String brand : summary.keySet()) {
            for (String category : summary.get(brand).keySet()) {
                System.out.println(brand + " -> " + category + " -> " + summary.get(brand).get(category));
            }
        }
    }

    private static void printResults(List<Item> items) {
        if (items.isEmpty()) {
            System.out.println("No items found.");
        } else {
            for (Item item : items) {
                System.out.println(item.toString());
            }
        }
    }
}

