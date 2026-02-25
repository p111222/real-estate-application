# Real Estate Web Platform - MVP

## Tech Stack
- Java 17
- Spring Boot
- Spring Security (JWT)
- MySQL
- Swagger (OpenAPI)
- Maven

---

## Features
- User Registration & Login (Admin, Seller, Buyer)
- JWT Authentication
- Property Listing & Approval Workflow
- Favorites Management
- Appointment Scheduling
- Swagger API Documentation

---

## How to Run

### 1. Create Database
```sql
CREATE DATABASE realestate;
```

### 2. Update application.yml
Configure MySQL username & password.

### 3. Run Application
```bash
mvn clean install
mvn spring-boot:run
```

### 4. Open Swagger
```
http://localhost:8080/swagger-ui/index.html
```

---

## Testing
Full API testing can be done via:
- Swagger UI
- Postman Collection (included)

---

## Author
Prince Jain
