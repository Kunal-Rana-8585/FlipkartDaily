package com.appnivi.flipkartdaily.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(description = "Filter criteria for searching items. All filters are optional and can be combined.")
public class FilterCriteria {
    
    @Schema(description = "List of brand names to filter by", example = "[\"Amul\", \"Nestle\"]")
    private List<String> brands;
    
    @Schema(description = "List of categories to filter by", example = "[\"Milk\", \"Curd\"]")
    private List<String> categories;
    
    @Schema(description = "Minimum price (inclusive)", example = "50")
    private Integer priceFrom;
    
    @Schema(description = "Maximum price (inclusive)", example = "150")
    private Integer priceTo;
}

