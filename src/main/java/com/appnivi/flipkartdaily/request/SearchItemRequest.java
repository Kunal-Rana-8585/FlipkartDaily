package com.appnivi.flipkartdaily.request;

import com.appnivi.flipkartdaily.model.FilterCriteria;
import com.appnivi.flipkartdaily.model.SortCriteria;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SearchItemRequest {
    private FilterCriteria filters;
    private SortCriteria sortCriteria;
}

