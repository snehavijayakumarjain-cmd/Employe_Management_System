# Employee Management System

## Overview

Employee Management System (EMS) is a Spring Boot application that provides REST APIs for managing employee records. The project demonstrates CRUD (Create, Read, Update, Delete) operations using Spring Boot, Spring Data JPA, and MySQL.

---

## Features

* Add New Employees
* View Employee Details
* Update Employee Information
* Delete Employee Records
* RESTful API Architecture
* Database Integration with MySQL

---

## Tech Stack

### Backend

* Java 17
* Spring Boot 3
* Spring Data JPA
* Maven

### Database

* MySQL

### API Testing

* Postman

---

## Project Structure

```text
Employee-Management-System/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   ├── resources/
│   │   └── application.properties
│   │
│   └── test/
│
├── pom.xml
└── README.md
```

---

## API Endpoints

### Get All Employees

```http
GET /employees
```

### Get Employee By ID

```http
GET /employees/{id}
```

### Add Employee

```http
POST /employees
```

### Update Employee

```http
PUT /employees/{id}
```

### Delete Employee

```http
DELETE /employees/{id}
```

---

## Running the Project

### Clone Repository

```bash
git clone https://github.com/snehavijayakumarjain-cmd/Employe_Management_System.git
cd Employe_Management_System
```

### Configure Database

Update your `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ems
spring.datasource.username=root
spring.datasource.password=your_password
```

### Run Application

```bash
mvn spring-boot:run
```

Application starts on:

```text
http://localhost:8080
```

---

## Key Concepts Implemented

* REST API Development
* CRUD Operations
* Spring Boot Framework
* Spring Data JPA
* Database Connectivity
* Layered Architecture (Controller, Service, Repository)

---

## Future Enhancements

* Employee Search & Filtering
* Pagination
* Authentication & Authorization
* Frontend Integration
* Docker Deployment

---

## Author

Sneha Jain

GitHub:
https://github.com/snehavijayakumarjain-cmd

---

⭐ If you found this project useful, consider starring the repository.
