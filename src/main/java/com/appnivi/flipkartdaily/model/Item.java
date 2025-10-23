package com.appnivi.flipkartdaily.model;

import lombok.Data;

import java.util.Objects;

@Data
public class Item {
    private String brand;
    private String category;
    private Integer price;
    private Integer quantity;

    public Item() {
        this.quantity = 0;
    }

    public Item(String brand, String category, Integer price) {
        this.brand = brand;
        this.category = category;
        this.price = price;
        this.quantity = 0;
    }

    public void addQuantity(Integer qty) {
        if (qty < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        this.quantity += qty;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Item item = (Item) o;
        return Objects.equals(brand, item.brand) &&
               Objects.equals(category, item.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, category);
    }

    @Override
    public String toString() {
        return brand + ", " + category + ", " + quantity;
    }
}

