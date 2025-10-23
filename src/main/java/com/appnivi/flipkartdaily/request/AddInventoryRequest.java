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
@Schema(description = "Request object for adding inventory quantity to an existing item")
public class AddInventoryRequest {
    
    @Schema(description = "Brand name of the item", example = "Amul", required = true)
    private String brand;
    
    @Schema(description = "Category of the item", example = "Milk", required = true)
    private String category;
    
    @Schema(description = "Quantity to add to inventory", example = "10", required = true, minimum = "0")
    private Integer quantity;
}

