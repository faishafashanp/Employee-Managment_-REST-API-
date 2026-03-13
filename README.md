# Employee Management REST API

This project is a **Spring Boot REST API** for managing employee data in an organization.

The API provides endpoints to perform operations such as creating, retrieving, updating, and deleting employee records.  
It follows a layered architecture using **Controller, Service, and Repository layers** to maintain clean code structure and separation of concerns.

---

# Tech Stack

Backend
- Java
- Spring Boot
- Spring Data JPA
- Hibernate

Database
- MySQL

Libraries
- Lombok

Tools
- Maven
- Postman
- Git & GitHub

---

# Business Flow

1. Admin sends a request to create a new employee.
2. The system stores employee information in the database.
3. Admin can retrieve employee information.
4. Admin can update employee data.
5. Admin can delete employee records if necessary.

Business Flow Summary

Admin → Create Employee  
Admin → View Employee  
Admin → Update Employee  
Admin → Delete Employee  

---

# Role Based Authorization

This project focuses on **employee data management** through REST API endpoints.

Typically the API is accessed by **administrative users** who manage employee data.

Operations supported include:

- Create employee data
- Retrieve employee list
- Update employee information
- Delete employee records

---

# System Flow

The system follows a layered architecture.

Client Request  
↓  
Controller (Handle HTTP Request)  
↓  
Service Layer (Business Logic Processing)  
↓  
Repository Layer (Database Interaction)  
↓  
Database  
↓  
Response returned to Client

---

# API Endpoints

Employee Management

GET /employees  
GET /employees/{id}  
POST /employees  
PUT /employees/{id}  
DELETE /employees/{id}

These endpoints allow administrators to manage employee records using REST API.

---

# Author

Faisha Fasha Natasya Putri

GitHub = https://github.com/faishafashanp
LinkedIn = www.linkedin.com/in/faishafasha
