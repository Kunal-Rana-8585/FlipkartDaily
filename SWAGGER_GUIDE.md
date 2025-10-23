# Swagger/OpenAPI Documentation Guide

## Overview

This application includes comprehensive Swagger/OpenAPI 3.0 documentation for all REST API endpoints. Swagger provides an interactive interface to explore, test, and understand the API without writing any code.

## Accessing Swagger

### URLs

Once the application is running (default port 8080):

| Resource | URL | Description |
|----------|-----|-------------|
| **Swagger UI** | http://localhost:8080/swagger-ui.html | Interactive API documentation interface |
| **OpenAPI Spec (JSON)** | http://localhost:8080/api-docs | Raw OpenAPI 3.0 specification in JSON format |

### Quick Start

```bash
# Start the application
./mvnw spring-boot:run

# Open Swagger UI in your browser
open http://localhost:8080/swagger-ui.html
```

## Using Swagger UI

### Interface Overview

The Swagger UI provides:

1. **API Information** - Title, version, description, contact info
2. **Endpoint Groups** - Organized by tags (e.g., "Item Management")
3. **Endpoint Details** - Each endpoint shows:
   - HTTP method and path
   - Summary and description
   - Request parameters and body
   - Response codes and schemas
   - Example requests and responses

### Testing an Endpoint

Follow these steps to test any endpoint:

#### 1. Add Item Example

1. **Expand the Endpoint**
   - Click on `POST /api/items` to expand it

2. **Click "Try it out"**
   - This enables the request editor

3. **Edit the Request Body**
   ```json
   {
     "brand": "Amul",
     "category": "Milk",
     "price": 100
   }
   ```

4. **Click "Execute"**
   - Sends the request to the API

5. **View the Response**
   - Response code (e.g., 201 Created)
   - Response body with the created item
   - Response headers

#### 2. Search Items Example

1. **Expand** `POST /api/items/search`

2. **Click "Try it out"**

3. **Select an Example** from the dropdown:
   - "Search by Brand"
   - "Search by Category with Price DESC"
   - "Search by Price Range"
   - "Multiple Filters"

4. **Or enter custom criteria**:
   ```json
   {
     "filters": {
       "categories": ["Milk"],
       "priceFrom": 70,
       "priceTo": 100
     },
     "sortCriteria": {
       "sortBy": "PRICE",
       "sortOrder": "DESC"
     }
   }
   ```

5. **Execute and view results**

## Available Endpoints

### Item Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/items` | Add a new item to catalog |
| POST | `/api/items/inventory` | Add inventory to existing item |
| POST | `/api/items/search` | Search items with filters |
| GET | `/api/items` | Get all items |
| GET | `/api/items/summary` | Get inventory summary |
| DELETE | `/api/items` | Clear all inventory |

### Detailed Endpoint Information

Each endpoint in Swagger UI shows:

- **Summary**: Brief description
- **Description**: Detailed explanation
- **Request Body**: 
  - Schema definition
  - Example requests (multiple examples for complex endpoints)
  - Required/optional fields
  - Field descriptions and validations
- **Responses**:
  - 200/201: Success response with schema
  - 400: Bad request (validation errors)
  - 404: Not found (item doesn't exist)
  - 409: Conflict (item already exists)

## Schema Definitions

Swagger UI includes detailed schemas for all DTOs:

### AddItemRequest
```json
{
  "brand": "string",      // Brand name (required)
  "category": "string",   // Category (required)
  "price": integer        // Price in rupees (required, min: 1)
}
```

### AddInventoryRequest
```json
{
  "brand": "string",      // Brand name (required)
  "category": "string",   // Category (required)
  "quantity": integer     // Quantity to add (required, min: 0)
}
```

### SearchItemRequest
```json
{
  "filters": {
    "brands": ["string"],         // Optional list of brands
    "categories": ["string"],     // Optional list of categories
    "priceFrom": integer,         // Optional min price
    "priceTo": integer           // Optional max price
  },
  "sortCriteria": {
    "sortBy": "PRICE|QUANTITY",  // Default: PRICE
    "sortOrder": "ASC|DESC"      // Default: ASC
  }
}
```

### ItemResponse
```json
{
  "brand": "string",
  "category": "string",
  "price": integer,
  "quantity": integer
}
```

### ApiResponse
```json
{
  "success": boolean,
  "message": "string",
  "data": object
}
```

## Example Workflows

### Workflow 1: Complete Inventory Setup

Use Swagger UI to:

1. **Add Items** (POST `/api/items`)
   ```json
   {"brand": "Amul", "category": "Milk", "price": 100}
   {"brand": "Nestle", "category": "Milk", "price": 60}
   ```

2. **Add Inventory** (POST `/api/items/inventory`)
   ```json
   {"brand": "Amul", "category": "Milk", "quantity": 10}
   {"brand": "Nestle", "category": "Milk", "quantity": 5}
   ```

3. **View Summary** (GET `/api/items/summary`)
   - See the complete inventory

4. **Search** (POST `/api/items/search`)
   - Test different filter combinations

### Workflow 2: Testing Search Capabilities

1. **Search by Brand**
   - Use example: "Search by Brand"
   - Modify brand name as needed

2. **Search by Price Range**
   - Use example: "Search by Price Range"
   - Adjust price range

3. **Combined Filters**
   - Use example: "Multiple Filters"
   - Test complex searches

4. **Different Sort Orders**
   - Change `sortBy` to "QUANTITY"
   - Change `sortOrder` to "DESC"

## Advanced Features

### Multiple Example Requests

The search endpoint includes 4 pre-configured examples:

1. **Search by Brand** - Filter by single brand
2. **Search by Category with Price DESC** - Category filter with descending sort
3. **Search by Price Range** - Filter by price from-to
4. **Multiple Filters** - Combine all filter types

Click the example dropdown to try each one.

### Response Codes

Swagger UI shows all possible response codes:

- **201 Created** - Item successfully created
- **200 OK** - Request successful
- **400 Bad Request** - Invalid request parameters
- **404 Not Found** - Item not found
- **409 Conflict** - Item already exists

Each response code includes:
- Description
- Example response body
- Response schema

### Schema Explorer

Click on "Schemas" at the bottom to see:
- All DTOs and their structure
- Required vs optional fields
- Field descriptions
- Validation rules
- Example values

## Exporting API Specification

### Download OpenAPI Spec

```bash
# Get the OpenAPI JSON specification
curl http://localhost:8080/api-docs > flipkart-daily-openapi.json

# Or open in browser and save
open http://localhost:8080/api-docs
```

### Uses for OpenAPI Spec

- **Code Generation** - Generate client libraries in any language
- **API Testing** - Import into Postman or other tools
- **Documentation** - Generate static documentation
- **Validation** - Validate requests/responses

## Configuration

The Swagger configuration is managed in:

### application.properties
```properties
springdoc.api-docs.path=/api-docs
springdoc.swagger-ui.path=/swagger-ui.html
springdoc.swagger-ui.operations-sorter=alpha
springdoc.swagger-ui.tags-sorter=alpha
springdoc.swagger-ui.doc-expansion=none
```

### OpenApiConfig.java
Contains:
- API title and description
- Version information
- Contact details
- License information
- Server URLs

## Best Practices

### When Using Swagger UI

1. **Start with GET endpoints** - Less risk, easy to test
2. **Use provided examples** - Pre-validated requests
3. **Test success cases first** - Ensure basic functionality
4. **Then test error cases** - Invalid data, missing items
5. **Clear inventory when needed** - DELETE endpoint resets state

### Testing Workflow

```
1. Clear inventory (DELETE /api/items)
2. Add items (POST /api/items) x 4
3. Add inventory (POST /api/items/inventory) x 4
4. View summary (GET /api/items/summary)
5. Test searches (POST /api/items/search)
6. Repeat as needed
```

## Troubleshooting

### Swagger UI Not Loading

```bash
# Check if application is running
curl http://localhost:8080/api/items

# Verify Swagger paths
curl http://localhost:8080/api-docs
```

### Port Already in Use

Change port in `application.properties`:
```properties
server.port=8081
```

Then access at: http://localhost:8081/swagger-ui.html

### CORS Issues

If accessing from a web app, CORS is configured in:
```properties
allowed.origins=http://localhost:3000
```

## Comparison with Other Tools

| Feature | Swagger UI | Postman | curl |
|---------|-----------|---------|------|
| Interactive | ✅ Yes | ✅ Yes | ❌ No |
| No Installation | ✅ Yes | ❌ No | ✅ Yes |
| Live Documentation | ✅ Yes | ⚠️ Import needed | ❌ No |
| Request Examples | ✅ Auto | ⚠️ Manual | ⚠️ Manual |
| Response Schemas | ✅ Yes | ✅ Yes | ❌ No |
| Best For | Quick testing | Full workflow | Scripting |

## Additional Resources

- **OpenAPI Specification**: https://swagger.io/specification/
- **springdoc-openapi Docs**: https://springdoc.org/
- **Swagger UI**: https://swagger.io/tools/swagger-ui/

## Summary

Swagger UI is the **fastest way** to:
- ✅ Understand the API
- ✅ Test endpoints
- ✅ See request/response formats
- ✅ Validate your integration

**Recommended for**: Development, testing, demos, and API exploration.

Start exploring now: http://localhost:8080/swagger-ui.html

