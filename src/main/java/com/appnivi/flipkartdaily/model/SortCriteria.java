package com.appnivi.flipkartdaily.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@Schema(description = "Sort criteria for ordering search results. Default is PRICE ascending.")
public class SortCriteria {
    
    @Schema(description = "Field to sort by", example = "PRICE", defaultValue = "PRICE", 
            allowableValues = {"PRICE", "QUANTITY"})
    private SortBy sortBy;
    
    @Schema(description = "Sort order", example = "ASC", defaultValue = "ASC", 
            allowableValues = {"ASC", "DESC"})
    private SortOrder sortOrder;

    public SortCriteria() {
        this.sortBy = SortBy.PRICE;
        this.sortOrder = SortOrder.ASC;
    }

    public SortCriteria(SortBy sortBy, SortOrder sortOrder) {
        this.sortBy = sortBy != null ? sortBy : SortBy.PRICE;
        this.sortOrder = sortOrder != null ? sortOrder : SortOrder.ASC;
    }

    public enum SortBy {
        PRICE,
        QUANTITY
    }

    public enum SortOrder {
        ASC,
        DESC
    }
}

