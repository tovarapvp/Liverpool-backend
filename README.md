# Liverpool Order Management System — Backend

A microservices-based REST API for managing customers and orders, built with **Java 17** and **Spring Boot 3**.

## Architecture

The system consists of two independent microservices:

| Service | Port | Description | Swagger UI |
|---------|------|-------------|------------|
| **Customer Service** | 8081 | Customer CRUD operations | [http://localhost:8081/swagger-ui.html](http://localhost:8081/swagger-ui.html) |
| **Order Service** | 8082 | Order CRUD operations | [http://localhost:8082/swagger-ui.html](http://localhost:8082/swagger-ui.html) |

## Tech Stack

- **Java 17**
- **Spring Boot 3.2.3**
- **Spring Data JPA** — Data persistence
- **H2 Database** — In-memory database (pre-loaded with seed data)
- **Jakarta Validation** — Request validation
- **SpringDoc OpenAPI** — Swagger UI documentation
- **Maven** — Build and dependency management

## Getting Started

### Prerequisites

- Java 17 or higher installed
- Maven 3.6+ installed (or use the Maven wrapper `./mvnw`)

### Running the Services

**1. Clone the repository:**
```bash
git clone <repository-url>
cd prueba-tecnica-backend
```

**2. Start the Customer Service (Terminal 1):**
```bash
cd customer-service
../mvnw spring-boot:run
```

**3. Start the Order Service (Terminal 2):**
```bash
cd order-service
../mvnw spring-boot:run
```

### Database Access

Both services use H2 in-memory databases. You can access the H2 Console:

- **Customer DB**: [http://localhost:8081/h2-console](http://localhost:8081/h2-console)
  - JDBC URL: `jdbc:h2:mem:customersdb`
  - Username: `sa`, Password: *(empty)*

- **Order DB**: [http://localhost:8082/h2-console](http://localhost:8082/h2-console)
  - JDBC URL: `jdbc:h2:mem:ordersdb`
  - Username: `sa`, Password: *(empty)*

## API Endpoints

### Customer Service (`http://localhost:8081`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/customers` | List all customers |
| `GET` | `/api/customers/{id}` | Get customer by ID |
| `POST` | `/api/customers` | Create a new customer |
| `PUT` | `/api/customers/{id}` | Update a customer |
| `DELETE` | `/api/customers/{id}` | Delete a customer |

**Example — Create Customer:**
```json
POST /api/customers
{
  "firstName": "Carlos",
  "lastNamePaternal": "Garcia",
  "lastNameMaternal": "Lopez",
  "email": "carlos@example.com",
  "shippingAddress": "Av. Insurgentes 1234, CDMX"
}
```

### Order Service (`http://localhost:8082`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/orders` | List all orders |
| `GET` | `/api/orders/{id}` | Get order by ID |
| `GET` | `/api/orders/customer/{id}` | Get orders by customer |
| `POST` | `/api/orders` | Create a new order |
| `PUT` | `/api/orders/{id}` | Update an order |
| `DELETE` | `/api/orders/{id}` | Delete an order |

**Example — Create Order:**
```json
POST /api/orders
{
  "customerId": 1,
  "items": [
    {
      "productCode": "LIV-LAPTOP-001",
      "quantity": 1,
      "price": 3499.99
    },
    {
      "productCode": "LIV-MOUSE-003",
      "quantity": 2,
      "price": 399.99
    }
  ]
}
```

## Seed Data

Both services come pre-loaded with sample data:
- **5 customers** with Mexican addresses
- **5 orders** with various items and statuses (PENDING, CONFIRMED, SHIPPED, DELIVERED)

## Design Patterns & Best Practices

- **Layered Architecture**: Controller → Service → Repository
- **DTO Pattern**: Separate DTOs for request validation
- **Global Exception Handling**: Consistent error responses via `@RestControllerAdvice`
- **Bean Validation**: Jakarta annotations for input validation
- **CORS enabled**: For frontend integration

## Project Structure

```
prueba-tecnica-backend/
├── pom.xml                    # Parent POM
├── customer-service/
│   ├── pom.xml
│   └── src/main/java/com/liverpool/customers/
│       ├── controller/        # REST endpoints
│       ├── service/           # Business logic
│       ├── repository/        # Data access
│       ├── model/             # JPA entities
│       ├── dto/               # Data Transfer Objects
│       ├── exception/         # Error handling
│       └── config/            # Swagger configuration
├── order-service/
│   ├── pom.xml
│   └── src/main/java/com/liverpool/orders/
│       ├── controller/
│       ├── service/
│       ├── repository/
│       ├── model/
│       ├── dto/
│       ├── exception/
│       └── config/
```
