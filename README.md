# Flipkart Daily - Grocery and Daily Essentials Delivery System

A Spring Boot application for managing grocery and daily essentials inventory with advanced search and filtering capabilities.

## Overview

Flipkart Daily is designed to deliver groceries and daily essentials by next morning. This application provides a comprehensive browsing feature where users can search for items from inventory using various filters and sorting criteria.

## Features

### Core Features
1. **Add Item** - Define items in the inventory with brand, category, and price
2. **Add Inventory** - Add available quantity for items
3. **Search Items** - Search inventory using multiple filters:
   - Brand filter (single or multiple brands)
   - Category filter (single or multiple categories)
   - Price range filter (from and to prices)
   - Combination of multiple filters
4. **Sort Results** - Order search results by:
   - Price (ascending/descending) - default is ascending
   - Quantity (ascending/descending)

### Design Principles
- Clean architecture with proper separation of concerns
- Extensible design for adding new filters and sort criteria
- In-memory data structure (no database required)
- RESTful API design
- Comprehensive exception handling
- Thread-safe implementation using ConcurrentHashMap
- Full unit and integration test coverage

## Project Structure

```
src/
├── main/
│   ├── java/com/appnivi/flipkartdaily/
│   │   ├── FlipkartDailyApplication.java    # Main application
│   │   ├── DemoRunner.java                       # Demo command-line runner
│   │   ├── controller/
│   │   │   └── ItemController.java               # REST API endpoints
│   │   ├── service/
│   │   │   └── ItemService.java                  # Service interface
│   │   ├── serviceImpl/
│   │   │   └── ItemServiceImpl.java              # Service implementation
│   │   ├── model/
│   │   │   ├── Item.java                         # Item entity
│   │   │   ├── FilterCriteria.java               # Filter model
│   │   │   └── SortCriteria.java                 # Sort model
│   │   ├── request/
│   │   │   ├── AddItemRequest.java               # Add item DTO
│   │   │   ├── AddInventoryRequest.java          # Add inventory DTO
│   │   │   └── SearchItemRequest.java            # Search request DTO
│   │   ├── response/
│   │   │   ├── ApiResponse.java                  # Generic API response
│   │   │   └── ItemResponse.java                 # Item response DTO
│   │   └── exception/
│   │       ├── GlobalExceptionHandler.java       # Global exception handler
│   │       ├── ItemNotFoundException.java
│   │       ├── ItemAlreadyExistsException.java
│   │       └── InvalidRequestException.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/appnivi/flipkartdaily/
        ├── service/
        │   └── ItemServiceTest.java              # Service unit tests
        └── controller/
            └── ItemControllerTest.java           # Controller integration tests
```

## Technology Stack

- Java 17+
- Spring Boot 3.x
- Maven
- JUnit 5
- MockMvc for integration testing

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6+

### Build and Run

```bash
# Build the project
./mvnw clean install

# Run the application
./mvnw spring-boot:run
```

The application will start on `http://localhost:8080`

### Demo Execution

When the application starts, a demo runner automatically executes and demonstrates all features with sample data. Check the console output to see the demo in action.

## API Documentation (Swagger)

The application includes comprehensive Swagger/OpenAPI documentation for easy API exploration and testing.

### Accessing Swagger UI

Once the application is running, access the Swagger UI at:
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/api-docs

### Features of Swagger UI

- 📖 **Interactive Documentation** - Complete API documentation with request/response schemas
- 🧪 **Try It Out** - Test API endpoints directly from the browser
- 📝 **Request Examples** - Pre-populated example requests for all endpoints
- 📊 **Response Schemas** - Detailed response structure documentation
- 🔍 **Schema Definitions** - All DTOs and model classes documented

### Using Swagger UI

1. Start the application: `./mvnw spring-boot:run`
2. Open browser: http://localhost:8080/swagger-ui.html
3. Expand any endpoint to see details
4. Click "Try it out" to test the endpoint
5. Fill in the request body (examples provided)
6. Click "Execute" to send the request
7. View the response below

## API Endpoints

### 1. Add Item
**POST** `/api/items`

```json
{
  "brand": "Amul",
  "category": "Milk",
  "price": 100
}
```

Response:
```json
{
  "success": true,
  "message": "Item added successfully",
  "data": {
    "brand": "Amul",
    "category": "Milk",
    "price": 100,
    "quantity": 0
  }
}
```

### 2. Add Inventory
**POST** `/api/items/inventory`

```json
{
  "brand": "Amul",
  "category": "Milk",
  "quantity": 10
}
```

Response:
```json
{
  "success": true,
  "message": "Inventory added successfully",
  "data": {
    "brand": "Amul",
    "category": "Milk",
    "price": 100,
    "quantity": 10
  }
}
```

### 3. Search Items
**POST** `/api/items/search`

Search by brand:
```json
{
  "filters": {
    "brands": ["Nestle"]
  },
  "sortCriteria": {
    "sortBy": "PRICE",
    "sortOrder": "ASC"
  }
}
```

Search by category:
```json
{
  "filters": {
    "categories": ["Milk"]
  },
  "sortCriteria": {
    "sortBy": "PRICE",
    "sortOrder": "ASC"
  }
}
```

Search by price range:
```json
{
  "filters": {
    "priceFrom": 70,
    "priceTo": 100
  },
  "sortCriteria": {
    "sortBy": "PRICE",
    "sortOrder": "DESC"
  }
}
```

Search with multiple filters:
```json
{
  "filters": {
    "categories": ["Milk"],
    "brands": ["Amul", "Nestle"],
    "priceFrom": 50,
    "priceTo": 150
  },
  "sortCriteria": {
    "sortBy": "QUANTITY",
    "sortOrder": "DESC"
  }
}
```

### 4. Get All Items
**GET** `/api/items`

### 5. Get Inventory Summary
**GET** `/api/items/summary`

Response:
```json
{
  "success": true,
  "message": "Success",
  "data": {
    "Amul": {
      "Milk": 20,
      "Curd": 5
    },
    "Nestle": {
      "Milk": 5,
      "Curd": 10
    }
  }
}
```

### 6. Clear Inventory
**DELETE** `/api/items`

## Test Cases

### Run Tests
```bash
./mvnw test
```

### Test Coverage
- **Service Layer Tests** (`ItemServiceTest.java`): 30+ test cases covering all business logic
- **Controller Layer Tests** (`ItemControllerTest.java`): Integration tests for all API endpoints

Test scenarios include:
- Adding items with validation
- Adding inventory with various scenarios
- Searching by single and multiple filters
- Sorting by different criteria
- Edge cases and error handling
- Thread safety

## Sample Usage Scenarios

### Scenario 1: Basic Inventory Setup
```
AddItem(Amul, Milk, 100)
AddItem(Amul, Curd, 50)
AddItem(Nestle, Milk, 60)
AddItem(Nestle, Curd, 90)

AddInventory(Amul, Milk, 10)
AddInventory(Nestle, Milk, 5)
AddInventory(Nestle, Curd, 10)
AddInventory(Amul, Milk, 10)
AddInventory(Amul, Curd, 5)
```

Result:
```
Inventory:
Amul -> Milk -> 20
Amul -> Curd -> 5
Nestle -> Milk -> 5
Nestle -> Curd -> 10
```

### Scenario 2: Search by Brand
```
SearchItems("brand"=["Nestle"])
```

Result:
```
Nestle, Milk, 5
Nestle, Curd, 10
```

### Scenario 3: Search with Sorting
```
SearchItems("category"=["Milk"], Order_By=[Price, desc])
```

Result:
```
Amul, Milk, 20     (price: 100)
Nestle, Milk, 5    (price: 60)
```

### Scenario 4: Complex Multi-Filter Search
```
SearchItems(["category"=["Milk"], "price"=[70, 100]], Order_By=[Price, desc])
```

Result:
```
Amul, Milk, 20     (price: 100, within range 70-100)
```

## Extensibility

The system is designed to be easily extensible:

### Adding New Filters
1. Add new fields to `FilterCriteria` class
2. Update `applyFilters()` method in `ItemServiceImpl`
3. No changes needed to controller or client code

### Adding New Sort Criteria
1. Add new enum values to `SortCriteria.SortBy`
2. Update `sortItems()` method in `ItemServiceImpl`
3. No changes needed to controller or client code

## Exception Handling

The application handles various error scenarios:
- `ItemNotFoundException` - When item is not found in inventory
- `ItemAlreadyExistsException` - When trying to add duplicate items
- `InvalidRequestException` - When request parameters are invalid
- Generic exception handling for unexpected errors

All exceptions return appropriate HTTP status codes:
- 400 Bad Request - Invalid parameters
- 404 Not Found - Item not found
- 409 Conflict - Duplicate item
- 500 Internal Server Error - Unexpected errors

## Validation Rules

### Add Item
- Brand: Cannot be null or empty
- Category: Cannot be null or empty
- Price: Must be greater than 0

### Add Inventory
- Brand: Cannot be null or empty
- Category: Cannot be null or empty
- Quantity: Cannot be negative
- Item must exist in catalog

## Architecture Highlights

1. **Layered Architecture**: Clear separation between Controller, Service, and Data layers
2. **DTO Pattern**: Request and Response DTOs for clean API contracts
3. **Dependency Injection**: Spring-managed beans with constructor injection
4. **Global Exception Handling**: Centralized error handling with `@ControllerAdvice`
5. **Thread Safety**: ConcurrentHashMap for concurrent operations
6. **SOLID Principles**: Single responsibility, Open/closed for extension
7. **Test-Driven**: Comprehensive test coverage

## Future Enhancements

- Add user authentication and authorization
- Implement order placement and checkout
- Add shopping cart functionality
- Support for item images and descriptions
- Inventory alerts for low stock
- Analytics and reporting
- Redis/Database integration for persistence
- Caching layer for improved performance

## Contributors

Kunal - Initial implementation

## License

This is a demonstration project for educational purposes.
