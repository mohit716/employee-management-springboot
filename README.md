# Employee Management System (Spring Boot)

A clean REST API to manage employees, built with **Spring Boot 3**, **Spring Data JPA**, **Hibernate**, and **H2 Database**.  
The project demonstrates CRUD operations, data persistence, request validation, and interactive API documentation with **Swagger/OpenAPI**.

---

## 🚀 Features
- Create, Read, Update, and Delete (CRUD) employees
- RESTful API endpoints with clean architecture
- H2 in-memory database with initial seed data (`Alice`, `Bob`, `Carol`)
- Data validation for incoming requests
- Swagger UI for interactive API testing
- OpenAPI specification available at `/v3/api-docs`

---

## 🛠️ Tech Stack
- **Java 17**
- **Spring Boot 3.3.2**
- **Spring Web, Spring Data JPA, Validation**
- **H2 Database** (in-memory, for development/demo)
- **Lombok** (to reduce boilerplate code)
- **Swagger/OpenAPI** (springdoc-openapi 2.5.0)

---

## 📦 Getting Started

### 1. Clone the repository
```bash
git clone https://github.com/mohit716/employee-management-springboot.git
cd employee-management-springboot
```

### 2. Run the application
```bash
./mvnw spring-boot:run
```

### 3. Access the API
- Swagger UI: [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)  
- OpenAPI JSON: [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)  

### 4. Example Endpoints
- **GET** `/api/employees` → list all employees  
- **GET** `/api/employees/{id}` → get employee by ID  
- **POST** `/api/employees` → create employee  
- **PUT** `/api/employees/{id}` → update employee  
- **DELETE** `/api/employees/{id}` → delete employee  

---

## 🧪 Example Request (POST)
```json
{
  "name": "David Ray",
  "email": "david@example.com",
  "role": "Engineer"
}
```

---

## 📊 Seed Data
On startup, the database is populated with:
- Alice Johnson (Engineer)
- Bob Singh (QA)
- Carol Chen (Manager)

---

## 🚀 Next Steps (Enhancements)
- Switch to MySQL/Postgres for persistent storage
- Add Spring Security with JWT authentication
- Dockerize the application for easy deployment
- Deploy on Render/Heroku/AWS

---

## 📜 License
This project is licensed under the MIT License.
