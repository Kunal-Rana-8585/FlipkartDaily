package com.appnivi.flipkartdaily.response;

import com.appnivi.flipkartdaily.model.Item;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ItemResponse {
    private String brand;
    private String category;
    private Integer price;
    private Integer quantity;

    public ItemResponse() {
    }

    public ItemResponse(Item item) {
        this.brand = item.getBrand();
        this.category = item.getCategory();
        this.price = item.getPrice();
        this.quantity = item.getQuantity();
    }

    public ItemResponse(String brand, String category, Integer price, Integer quantity) {
        this.brand = brand;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }


    @Override
    public String toString() {
        return brand + ", " + category + ", " + quantity;
    }
}

