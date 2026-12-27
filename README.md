# Employee Management System

## Overview
A Spring Boot REST API for managing employees and departments. The project demonstrates layered architecture, DTOs, and JPA entity relationships.

## Features
- Employee CRUD operations
- Department CRUD operations
- Many-to-One relationship (Employee → Department)
- One-to-Many relationship (Department → Employees)
- DTO-based request and response handling
- Spring Data JPA with MySQL

## Tech Stack
- Java 
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven


## Project Structure
src
├── controller
├── dto
├── entity
├── repository
├── service
└── resources

## Database
MySQL

## How to Run

1. Clone the repository.
2. Create the following environment variables:
   - DB_USERNAME
   - DB_PASSWORD
3. Run:
   mvn spring-boot:run

## API Endpoints

Department
GET /departments
POST /departments
PUT /departments/{id}
DELETE /departments/{id}

Employee
GET /employees
POST /employees
PUT /employees/{id}
DELETE /employees/{id}

## Future Improvements
- Validation
- Global Exception Handling
- Swagger/OpenAPI
- Pagination and Sorting
- Authentication & Authorization

## Author
Jagan Ravi
