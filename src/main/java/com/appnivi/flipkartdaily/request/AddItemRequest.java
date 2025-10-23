package com.appnivi.flipkartdaily.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(description = "Request object for adding a new item to the catalog")
public class AddItemRequest {
    
    @Schema(description = "Brand name of the item", example = "Amul", required = true)
    private String brand;
    
    @Schema(description = "Category of the item", example = "Milk", required = true)
    private String category;
    
    @Schema(description = "Price of the item in rupees", example = "100", required = true, minimum = "1")
    private Integer price;
}

