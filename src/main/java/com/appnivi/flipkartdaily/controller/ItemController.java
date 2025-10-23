package com.appnivi.flipkartdaily.controller;

import com.appnivi.flipkartdaily.model.Item;
import com.appnivi.flipkartdaily.request.AddInventoryRequest;
import com.appnivi.flipkartdaily.request.AddItemRequest;
import com.appnivi.flipkartdaily.request.SearchItemRequest;
import com.appnivi.flipkartdaily.response.ApiResponse;
import com.appnivi.flipkartdaily.response.ItemResponse;
import com.appnivi.flipkartdaily.service.ItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/items")
@Tag(name = "Item Management", description = "APIs for managing grocery items and inventory")
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @Operation(
            summary = "Add a new item to catalog",
            description = "Create a new item in the catalog with brand, category, and price. Each item must have a unique brand-category combination.",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Item details to be added",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = AddItemRequest.class),
                            examples = @ExampleObject(
                                    name = "Add Milk",
                                    value = "{\"brand\": \"Amul\", \"category\": \"Milk\", \"price\": 100}"
                            )
                    )
            )
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "201",
                    description = "Item created successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ApiResponse.class)
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Invalid request parameters",
                    content = @Content(mediaType = "application/json")
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "409",
                    description = "Item already exists",
                    content = @Content(mediaType = "application/json")
            )
    })
    @PostMapping
    public ResponseEntity<ApiResponse<ItemResponse>> addItem(@RequestBody AddItemRequest request) {
        Item item = itemService.addItem(
                request.getBrand(),
                request.getCategory(),
                request.getPrice()
        );
        
        ItemResponse response = new ItemResponse(item);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Item added successfully", response));
    }

    @Operation(
            summary = "Add inventory to an existing item",
            description = "Add quantity to an existing item's inventory. The item must already exist in the catalog.",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Inventory details to be added",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = AddInventoryRequest.class),
                            examples = @ExampleObject(
                                    name = "Add 10 units",
                                    value = "{\"brand\": \"Amul\", \"category\": \"Milk\", \"quantity\": 10}"
                            )
                    )
            )
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Inventory added successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ApiResponse.class)
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Invalid request parameters",
                    content = @Content(mediaType = "application/json")
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Item not found in catalog",
                    content = @Content(mediaType = "application/json")
            )
    })
    @PostMapping("/inventory")
    public ResponseEntity<ApiResponse<ItemResponse>> addInventory(@RequestBody AddInventoryRequest request) {
        Item item = itemService.addInventory(
                request.getBrand(),
                request.getCategory(),
                request.getQuantity()
        );
        
        ItemResponse response = new ItemResponse(item);
        return ResponseEntity
                .ok(ApiResponse.success("Inventory added successfully", response));
    }

    @Operation(
            summary = "Search items with filters and sorting",
            description = "Search items using multiple filter criteria (brand, category, price range) and sort results. " +
                    "Filters can be combined. Default sort is by price ascending.",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Search criteria including filters and sort options",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = SearchItemRequest.class),
                            examples = {
                                    @ExampleObject(
                                            name = "Search by Brand",
                                            value = "{\"filters\": {\"brands\": [\"Nestle\"]}, \"sortCriteria\": {\"sortBy\": \"PRICE\", \"sortOrder\": \"ASC\"}}"
                                    ),
                                    @ExampleObject(
                                            name = "Search by Category with Price DESC",
                                            value = "{\"filters\": {\"categories\": [\"Milk\"]}, \"sortCriteria\": {\"sortBy\": \"PRICE\", \"sortOrder\": \"DESC\"}}"
                                    ),
                                    @ExampleObject(
                                            name = "Search by Price Range",
                                            value = "{\"filters\": {\"priceFrom\": 70, \"priceTo\": 100}, \"sortCriteria\": {\"sortBy\": \"PRICE\", \"sortOrder\": \"ASC\"}}"
                                    ),
                                    @ExampleObject(
                                            name = "Multiple Filters",
                                            value = "{\"filters\": {\"categories\": [\"Milk\"], \"brands\": [\"Amul\", \"Nestle\"], \"priceFrom\": 50, \"priceTo\": 150}, \"sortCriteria\": {\"sortBy\": \"QUANTITY\", \"sortOrder\": \"DESC\"}}"
                                    )
                            }
                    )
            )
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Search completed successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ApiResponse.class)
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Invalid search criteria",
                    content = @Content(mediaType = "application/json")
            )
    })
    @PostMapping("/search")
    public ResponseEntity<ApiResponse<List<ItemResponse>>> searchItems(@RequestBody SearchItemRequest request) {
        List<Item> items = itemService.searchItems(
                request.getFilters(),
                request.getSortCriteria()
        );
        
        List<ItemResponse> response = items.stream()
                .map(ItemResponse::new)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(
            summary = "Get all items in inventory",
            description = "Retrieve a list of all items currently in the inventory, regardless of quantity."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Successfully retrieved all items",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ApiResponse.class)
                    )
            )
    })
    @GetMapping
    public ResponseEntity<ApiResponse<List<ItemResponse>>> getAllItems() {
        Map<String, Item> items = itemService.getAllItems();
        
        List<ItemResponse> response = items.values().stream()
                .map(ItemResponse::new)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(
            summary = "Get inventory summary",
            description = "Get a hierarchical summary of inventory grouped by brand and category with quantities. " +
                    "Returns a map structure: Brand -> Category -> Quantity."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Successfully retrieved inventory summary",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ApiResponse.class),
                            examples = @ExampleObject(
                                    name = "Inventory Summary",
                                    value = "{\"success\": true, \"message\": \"Success\", \"data\": {\"Amul\": {\"Milk\": 20, \"Curd\": 5}, \"Nestle\": {\"Milk\": 5, \"Curd\": 10}}}"
                            )
                    )
            )
    })
    @GetMapping("/summary")
    public ResponseEntity<ApiResponse<Map<String, Map<String, Integer>>>> getInventorySummary() {
        Map<String, Map<String, Integer>> summary = itemService.getInventorySummary();
        return ResponseEntity.ok(ApiResponse.success(summary));
    }

    @Operation(
            summary = "Clear all inventory",
            description = "Remove all items from the inventory. This operation is useful for testing and resets the entire catalog."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Inventory cleared successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ApiResponse.class)
                    )
            )
    })
    @DeleteMapping
    public ResponseEntity<ApiResponse<String>> clearInventory() {
        itemService.clearInventory();
        return ResponseEntity.ok(ApiResponse.success("Inventory cleared successfully", null));
    }
}

