# Quick Start Guide - Flipkart Daily

This guide will help you get started with the Flipkart Daily application quickly.

## Prerequisites

- Java 17 or higher
- Maven 3.6+ (or use the included Maven wrapper)

## Running the Application

### Option 1: Spring Boot Application (Recommended)

This option runs the full Spring Boot application with REST API endpoints and automatic demo execution.

```bash
# Make mvnw executable (first time only)
chmod +x mvnw

# Run the application
./mvnw spring-boot:run
```

The application will:
1. Start on `http://localhost:8080`
2. Automatically execute a demo showing all features
3. Expose REST API endpoints
4. Provide Swagger UI at http://localhost:8080/swagger-ui.html

### Option 2: Standalone Main Class

This option runs a simple Java main class without Spring Boot.

```bash
# Compile the code
./mvnw clean compile

# Run the standalone Main class
./mvnw exec:java -Dexec.mainClass="com.appnivi.flipkartdaily.Main"
```

## Testing the Application

### Run All Tests

```bash
./mvnw test
```

### Run Specific Test Class

```bash
# Service tests
./mvnw test -Dtest=ItemServiceTest

# Controller tests
./mvnw test -Dtest=ItemControllerTest
```

## Using the REST API

Once the Spring Boot application is running, you can test the API using:
1. **Swagger UI** (Recommended): http://localhost:8080/swagger-ui.html
2. **curl** commands (shown below)
3. **Postman** using the provided collection

### Option 1: Using Swagger UI (Easiest)

1. Start the application: `./mvnw spring-boot:run`
2. Open browser: http://localhost:8080/swagger-ui.html
3. Explore and test all endpoints interactively

**Swagger UI Features:**
- 📖 Complete API documentation
- 🧪 Test endpoints directly in browser
- 📝 Pre-filled example requests
- 📊 Response schemas and examples

### Option 2: Using curl Commands

You can also test the API using curl commands:

### 1. Add an Item

```bash
curl -X POST http://localhost:8080/api/items \
  -H "Content-Type: application/json" \
  -d '{
    "brand": "Amul",
    "category": "Milk",
    "price": 100
  }'
```

### 2. Add Inventory

```bash
curl -X POST http://localhost:8080/api/items/inventory \
  -H "Content-Type: application/json" \
  -d '{
    "brand": "Amul",
    "category": "Milk",
    "quantity": 10
  }'
```

### 3. Search Items by Brand

```bash
curl -X POST http://localhost:8080/api/items/search \
  -H "Content-Type: application/json" \
  -d '{
    "filters": {
      "brands": ["Nestle"]
    },
    "sortCriteria": {
      "sortBy": "PRICE",
      "sortOrder": "ASC"
    }
  }'
```

### 4. Search Items by Category

```bash
curl -X POST http://localhost:8080/api/items/search \
  -H "Content-Type: application/json" \
  -d '{
    "filters": {
      "categories": ["Milk"]
    },
    "sortCriteria": {
      "sortBy": "PRICE",
      "sortOrder": "DESC"
    }
  }'
```

### 5. Search with Multiple Filters

```bash
curl -X POST http://localhost:8080/api/items/search \
  -H "Content-Type: application/json" \
  -d '{
    "filters": {
      "categories": ["Milk"],
      "priceFrom": 70,
      "priceTo": 100
    },
    "sortCriteria": {
      "sortBy": "PRICE",
      "sortOrder": "DESC"
    }
  }'
```

### 6. Get Inventory Summary

```bash
curl -X GET http://localhost:8080/api/items/summary
```

### 7. Get All Items

```bash
curl -X GET http://localhost:8080/api/items
```

### 8. Clear Inventory

```bash
curl -X DELETE http://localhost:8080/api/items
```

## Filter Options

### Available Filters

| Filter | Description | Type | Example |
|--------|-------------|------|---------|
| `brands` | Filter by one or more brands | Array of strings | `["Amul", "Nestle"]` |
| `categories` | Filter by one or more categories | Array of strings | `["Milk", "Curd"]` |
| `priceFrom` | Minimum price (inclusive) | Integer | `50` |
| `priceTo` | Maximum price (inclusive) | Integer | `150` |

### Combining Filters

You can combine multiple filters. Items must match ALL specified criteria:

```json
{
  "filters": {
    "brands": ["Amul"],
    "categories": ["Milk"],
    "priceFrom": 80,
    "priceTo": 120
  }
}
```

## Sort Options

### Available Sort Criteria

| Sort By | Description | Orders |
|---------|-------------|--------|
| `PRICE` | Sort by item price | `ASC` (default), `DESC` |
| `QUANTITY` | Sort by available quantity | `ASC`, `DESC` |

### Example Sort Criteria

```json
{
  "sortCriteria": {
    "sortBy": "PRICE",
    "sortOrder": "DESC"
  }
}
```

## Building for Production

```bash
# Build the JAR file
./mvnw clean package

# Run the JAR
java -jar target/flipkart-daily-1.0.0.jar
```

## Troubleshooting

### Permission Denied on mvnw

```bash
chmod +x mvnw
```

### Port 8080 Already in Use

Edit `src/main/resources/application.properties` and change:
```properties
server.port=8081
```

### Java Version Issues

Ensure you're using Java 17 or higher:
```bash
java -version
```

## Project Structure Overview

```
src/
├── main/java/com/appnivi/flipkartdaily/
│   ├── Main.java                          # Standalone driver class
│   ├── DemoRunner.java                    # Spring Boot demo runner
│   ├── FlipkartDailyApplication.java      # Main Spring Boot class
│   ├── controller/                        # REST API endpoints
│   ├── service/                           # Business logic interface
│   ├── serviceImpl/                       # Business logic implementation
│   ├── model/                             # Domain models
│   ├── request/                           # Request DTOs
│   ├── response/                          # Response DTOs
│   └── exception/                         # Exception handling
└── test/java/                             # Unit & integration tests
```

## Next Steps

1. Review the comprehensive test cases in `src/test/java/`
2. Check the detailed documentation in `README.md`
3. Explore the code structure and extensibility features
4. Try adding your own items, filters, and sort criteria

## Support

For issues or questions, refer to:
- Main documentation: `README.md`
- Source code comments
- Test cases for examples

