# FoodExpress Backend - Online Food Ordering System

Spring Boot backend for an Online Food Ordering System.

## Tech Stack

- Java 21
- Spring Boot
- Spring Data JPA
- Spring Security
- JWT Authentication
- MySQL
- Maven

## Main Features

- JWT based sign up and sign in
- Role based authorization: ADMIN and CUSTOMER
- Food item CRUD
- Category CRUD
- Cart operations
- Order processing
- Payment processing
- Exception handling
- Layered architecture: Controller, Service, Repository

## Default Admin Account

```text
Email: admin@foodexpress.com
Password: 123456
```

## Database Setup

Create MySQL database manually or let Spring Boot create it automatically:

```sql
CREATE DATABASE foodexpress_db;
```

Update `src/main/resources/application.properties`:

```properties
spring.datasource.username=root
spring.datasource.password=your_mysql_password
```

## Run Project

```bash
mvn clean install
mvn spring-boot:run
```

Backend runs on:

```text
http://localhost:8080
```

## API Endpoints

### Auth

```text
POST /api/auth/signup
POST /api/auth/signin
```

### Foods

```text
GET    /api/foods
GET    /api/foods/{id}
POST   /api/foods
PUT    /api/foods/{id}
DELETE /api/foods/{id}
```

### Categories

```text
GET    /api/categories
POST   /api/categories
PUT    /api/categories/{id}
DELETE /api/categories/{id}
```

### Cart

```text
GET    /api/cart
POST   /api/cart/items
PUT    /api/cart/items/{cartItemId}?quantity=2
DELETE /api/cart/items/{cartItemId}
```

### Orders

```text
POST  /api/orders
GET   /api/orders/my
GET   /api/orders
PATCH /api/orders/{id}/status
PATCH /api/orders/{id}/cancel
```

### Payments

```text
POST /api/payments
GET  /api/payments
GET  /api/payments/{id}
```

## Sample Requests

### Sign Up

```json
{
  "fullName": "Aditha Anusara",
  "email": "aditha@gmail.com",
  "password": "123456",
  "phone": "0771234567"
}
```

### Sign In

```json
{
  "email": "admin@foodexpress.com",
  "password": "123456"
}
```

Use returned token in protected requests:

```text
Authorization: Bearer <token>
```

## Project Structure

```text
controller  - REST API controllers
service     - business logic
repository  - Spring Data JPA repositories
entity      - JPA entity classes
dto         - request/response DTO classes
security    - JWT and Spring Security classes
exception   - global exception handling
config      - security and data seeding
```
