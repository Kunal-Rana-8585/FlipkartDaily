package com.appnivi.flipkartdaily.service;

import com.appnivi.flipkartdaily.model.FilterCriteria;
import com.appnivi.flipkartdaily.model.Item;
import com.appnivi.flipkartdaily.model.SortCriteria;

import java.util.List;
import java.util.Map;

public interface ItemService {
    

    Item addItem(String brand, String category, Integer price);

    Item addInventory(String brand, String category, Integer quantity);

    List<Item> searchItems(FilterCriteria filterCriteria, SortCriteria sortCriteria);

    Map<String, Item> getAllItems();

    Map<String, Map<String, Integer>> getInventorySummary();

    void clearInventory();
}

