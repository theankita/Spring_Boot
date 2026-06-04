# EduTrack Records Portal

## Overview

EduTrack Records Portal is a Spring Boot REST API application designed for managing student academic records using MongoDB as the database.

The project demonstrates modern backend development practices by implementing RESTful APIs, NoSQL document storage, and a clean layered architecture. It enables efficient creation, retrieval, updating, and deletion of student records through HTTP endpoints.

The system can:

* Create and manage student records
* Store data in MongoDB documents
* Perform CRUD operations through REST APIs
* Retrieve student information efficiently
* Handle JSON-based data exchange
* Demonstrate Spring Data MongoDB integration

---

## Features

* Create student records
* Retrieve all student records
* Retrieve student by ID
* Update student information
* Delete student records
* JSON-based document storage
* Flexible NoSQL schema design
* RESTful API implementation
* Layered architecture (Controller-Service-Repository)
* MongoDB integration

---

## Technologies Used

### Programming Language

* Java 17+

### Backend Framework

* Spring Boot
* Spring Web

### Database

* MongoDB

### Data Access Layer

* Spring Data MongoDB

### Development & Testing Tools

* MongoDB Compass
* Postman

### Concepts

* RESTful API Development
* CRUD Operations
* NoSQL Databases
* Document-Oriented Storage
* Dependency Injection
* Layered Architecture

---

## Project Structure

```bash
EduTrackRecordsPortal/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── edutrack/
│   │   │           ├── controller/
│   │   │           ├── service/
│   │   │           ├── repository/
│   │   │           ├── model/
│   │   │           └── EduTrackRecordsPortalApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
└── README.md
```

---

## Architecture Flow

```text
Client Request
      ↓
Controller Layer
      ↓
Service Layer
      ↓
Repository Layer
      ↓
MongoDB Database
      ↓
JSON Response Returned
```

---

## Core Modules

### 1. Controller Layer

Handles incoming HTTP requests and maps them to appropriate service methods.

### 2. Service Layer

Contains business logic and processes student record operations.

### 3. Repository Layer

Interacts with MongoDB using Spring Data MongoDB repositories.

### 4. MongoDB Database

Stores student information as JSON-like documents for flexible data management.

### 5. REST API Layer

Provides endpoints for creating, reading, updating, and deleting student records.

---

## API Features

* POST API for student creation
* GET API for retrieving records
* GET By ID functionality
* PUT API for updating records
* DELETE API for removing records
* JSON request and response handling

---

## How to Run the Project

### Step 1: Clone Repository

```bash
git clone https://github.com/theankita/Spring_Boot.git
```

### Step 2: Configure MongoDB

Ensure MongoDB is installed and running locally.

Default connection:

```properties
spring.data.mongodb.uri=mongodb://localhost:27017/edutrackdb
```

### Step 3: Open Project

Import the project into IntelliJ IDEA, Eclipse, or VS Code.

### Step 4: Install Dependencies

Maven will automatically download required dependencies.

```bash
mvn clean install
```

### Step 5: Run Application

```bash
mvn spring-boot:run
```

Or run the main Spring Boot application class from your IDE.

### Step 6: Test APIs

Use Postman to test API endpoints.

---

## Requirements

```txt
Java 17+
Spring Boot
MongoDB
MongoDB Compass
Maven
Postman
```

---

## Future Improvements

* Student authentication and authorization
* Pagination and sorting support
* Advanced search and filtering
* Swagger API documentation
* Role-based access control
* Cloud deployment
* Student performance analytics

---

## Learning Outcomes

This project helps in understanding:

* Spring Boot Development
* REST API Design
* MongoDB Integration
* Spring Data MongoDB
* CRUD Operations
* Layered Architecture
* Backend Application Development

---

## Author

**Ankita Dnyanoba Shinde**

GitHub: https://github.com/theankita

Repository: https://github.com/theankita/Spring_Boot
