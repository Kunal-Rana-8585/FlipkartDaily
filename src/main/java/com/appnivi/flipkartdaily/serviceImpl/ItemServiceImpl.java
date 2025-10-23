package com.appnivi.flipkartdaily.serviceImpl;

import com.appnivi.flipkartdaily.exception.InvalidRequestException;
import com.appnivi.flipkartdaily.exception.ItemAlreadyExistsException;
import com.appnivi.flipkartdaily.exception.ItemNotFoundException;
import com.appnivi.flipkartdaily.model.FilterCriteria;
import com.appnivi.flipkartdaily.model.Item;
import com.appnivi.flipkartdaily.model.SortCriteria;
import com.appnivi.flipkartdaily.service.ItemService;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;


@Service
public class ItemServiceImpl implements ItemService {

    // In-memory storage using ConcurrentHashMap for thread safety
    private final Map<String, Item> inventory = new ConcurrentHashMap<>();

    @Override
    public Item addItem(String brand, String category, Integer price) {
        // Validation
        validateAddItemRequest(brand, category, price);

        String key = getKey(brand, category);
        
        // Check if item already exists
        if (inventory.containsKey(key)) {
            throw new ItemAlreadyExistsException(brand, category);
        }

        Item item = new Item(brand, category, price);
        inventory.put(key, item);
        
        return item;
    }

    @Override
    public Item addInventory(String brand, String category, Integer quantity) {
        // Validation
        validateAddInventoryRequest(brand, category, quantity);

        String key = getKey(brand, category);
        
        // Check if item exists
        Item item = inventory.get(key);
        if (item == null) {
            throw new ItemNotFoundException(brand, category);
        }

        item.addQuantity(quantity);
        
        return item;
    }

    @Override
    public List<Item> searchItems(FilterCriteria filterCriteria, SortCriteria sortCriteria) {
        // Create final references for use in lambda
        final FilterCriteria finalFilterCriteria = (filterCriteria != null) ? filterCriteria : new FilterCriteria();
        final SortCriteria finalSortCriteria = (sortCriteria != null) ? sortCriteria : new SortCriteria();

        // Apply filters
        List<Item> filteredItems = inventory.values().stream()
                .filter(item -> applyFilters(item, finalFilterCriteria))
                .collect(Collectors.toList());

        // Apply sorting
        sortItems(filteredItems, finalSortCriteria);

        return filteredItems;
    }

    @Override
    public Map<String, Item> getAllItems() {
        return new HashMap<>(inventory);
    }

    @Override
    public Map<String, Map<String, Integer>> getInventorySummary() {
        Map<String, Map<String, Integer>> summary = new TreeMap<>();
        
        for (Item item : inventory.values()) {
            summary.putIfAbsent(item.getBrand(), new TreeMap<>());
            summary.get(item.getBrand()).put(item.getCategory(), item.getQuantity());
        }
        
        return summary;
    }

    @Override
    public void clearInventory() {
        inventory.clear();
    }

    // Helper methods

    private String getKey(String brand, String category) {
        return brand + "#" + category;
    }

    private boolean applyFilters(Item item, FilterCriteria criteria) {
        // Filter by brand
        if (criteria.getBrands() != null && !criteria.getBrands().isEmpty()) {
            if (!criteria.getBrands().contains(item.getBrand())) {
                return false;
            }
        }

        // Filter by category
        if (criteria.getCategories() != null && !criteria.getCategories().isEmpty()) {
            if (!criteria.getCategories().contains(item.getCategory())) {
                return false;
            }
        }

        // Filter by price range
        if (criteria.getPriceFrom() != null && item.getPrice() < criteria.getPriceFrom()) {
            return false;
        }
        if (criteria.getPriceTo() != null && item.getPrice() > criteria.getPriceTo()) {
            return false;
        }

        return true;
    }

    private void sortItems(List<Item> items, SortCriteria sortCriteria) {
        Comparator<Item> comparator;

        // Determine sort field
        switch (sortCriteria.getSortBy()) {
            case QUANTITY:
                comparator = Comparator.comparing(Item::getQuantity);
                break;
            case PRICE:
            default:
                comparator = Comparator.comparing(Item::getPrice);
                break;
        }

        // Determine sort order
        if (sortCriteria.getSortOrder() == SortCriteria.SortOrder.DESC) {
            comparator = comparator.reversed();
        }

        items.sort(comparator);
    }

    private void validateAddItemRequest(String brand, String category, Integer price) {
        if (brand == null || brand.trim().isEmpty()) {
            throw new InvalidRequestException("Brand cannot be null or empty");
        }
        if (category == null || category.trim().isEmpty()) {
            throw new InvalidRequestException("Category cannot be null or empty");
        }
        if (price == null || price <= 0) {
            throw new InvalidRequestException("Price must be greater than 0");
        }
    }

    private void validateAddInventoryRequest(String brand, String category, Integer quantity) {
        if (brand == null || brand.trim().isEmpty()) {
            throw new InvalidRequestException("Brand cannot be null or empty");
        }
        if (category == null || category.trim().isEmpty()) {
            throw new InvalidRequestException("Category cannot be null or empty");
        }
        if (quantity == null || quantity < 0) {
            throw new InvalidRequestException("Quantity cannot be negative");
        }
    }
}

