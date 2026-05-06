# UTS Product Management API

A Spring Boot REST API for managing products with inventory and purchase functionality.

## Project Structure

```
uts/
├── src/main/java/com/p2/uts/
│   ├── UtsApplication.java                    # Main Spring Boot Application
│   ├── application/
│   │   └── service/
│   │       └── ProductService.java            # Business logic layer
│   ├── domain/
│   │   ├── model/
│   │   │   └── Product.java                   # Product entity
│   │   └── repository/
│   │       └── ProductRepository.java         # Repository interface
│   ├── infrastructure/
│   │   └── persistence/
│   │       ├── JpaProductRepository.java      # JPA repository
│   │       └── ProductRepositoryImpl.java      # Repository implementation
│   └── presentation/
│       └── controller/
│           └── ProductController.java         # REST API endpoints
├── src/main/resources/
│   └── application.properties                 # Configuration
└── pom.xml                                    # Maven configuration
```

## Features

- **Create Products**: Add new products with name, price, and stock
- **View All Products**: Retrieve all products
- **Get Product by ID**: Retrieve a specific product
- **Purchase Products**: Reduce stock when purchasing
- **Update Products**: Modify product details
- **Delete Products**: Remove products from the system

## API Endpoints

### 1. Create a Product
**POST** `/api/products`
```json
{
  "name": "Laptop",
  "price": 999.99,
  "stock": 10
}
```

### 2. Get All Products
**GET** `/api/products`

### 3. Get Product by ID
**GET** `/api/products/{id}`

### 4. Purchase a Product
**POST** `/api/products/{id}/purchase?quantity=2`

### 5. Update a Product
**PUT** `/api/products/{id}`
```json
{
  "name": "Gaming Laptop",
  "price": 1299.99,
  "stock": 15
}
```

### 6. Delete a Product
**DELETE** `/api/products/{id}`

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- PostgreSQL 10+

## Setup Instructions

### 1. Database Setup

Create a PostgreSQL database:
```sql
CREATE DATABASE uts_db;
```

### 2. Configure Database Connection

Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/uts_db
spring.datasource.username=postgres
spring.datasource.password=postgres
```

### 3. Build the Project

```bash
cd uts
./mvnw clean install
```

Or on Windows:
```bash
cd uts
mvnw.cmd clean install
```

### 4. Run the Application

```bash
./mvnw spring-boot:run
```

Or on Windows:
```bash
mvnw.cmd spring-boot:run
```

The application will start on `http://localhost:8080`

## Example Usage (cURL)

```bash
# Create a product
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Laptop","price":999.99,"stock":10}'

# Get all products
curl http://localhost:8080/api/products

# Get product by ID
curl http://localhost:8080/api/products/1

# Purchase a product
curl -X POST http://localhost:8080/api/products/1/purchase?quantity=2

# Update a product
curl -X PUT http://localhost:8080/api/products/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Gaming Laptop","price":1299.99,"stock":15}'

# Delete a product
curl -X DELETE http://localhost:8080/api/products/1
```

## Technology Stack

- **Spring Boot 4.0.6**: Web framework
- **Spring Data JPA**: Data persistence
- **PostgreSQL**: Database
- **Lombok**: Code generation (getters, setters, constructors)
- **Maven**: Build tool

## Database Schema

The application automatically creates the `product` table with the following schema:

```sql
CREATE TABLE product (
  id BIGSERIAL PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  price DOUBLE PRECISION NOT NULL,
  stock INT NOT NULL
);
```

## Error Handling

- **404 Not Found**: Product ID does not exist
- **400 Bad Request**: Invalid request body or insufficient stock
- **500 Internal Server Error**: Database or server error

## Notes

- Stock will be automatically decremented when a purchase is made
- The system prevents purchases if there's insufficient stock
- All timestamps and IDs are automatically managed by the database

