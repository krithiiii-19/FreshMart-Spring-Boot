# FreshMart POS System (Spring Boot)

## Overview

**FreshMart POS** is an enterprise-grade retail management solution designed to handle day-to-day supermarket operations. Built using a robust Java/Spring Boot architecture, this application ensures high type safety, modular design, and efficient data handling for inventory and billing systems.

## Core Philosophy

The project follows a standard **MVC (Model-View-Controller) pattern**, separating concerns between the database layer, business logic, and API endpoints. This design ensures the system is scalable, maintainable, and aligned with modern industry standards for backend development.

## Tech Stack

* **Backend:** Java 25, Spring Boot, Spring Web
* **Database:** MongoDB
* **Data Access:** Spring Data MongoDB (ODM)
* **Build Tool:** Maven
* **Architecture:** MVC Pattern

## Key Features

* **Inventory Management:** Real-time tracking of product stock levels, categories, and pricing.
* **Billing & Checkout:** A transactional system that validates stock availability and calculates accurate bill totals.
* **Inventory Automation:** Automated stock decrements upon successful checkout.
* **Modular API Design:** RESTful endpoints organized via Spring Controllers for high maintainability.

## Project Structure

The application follows standard Spring Boot conventions:

* `Model/` — Data structures mapping to MongoDB collections (e.g., `Product.java`)
* `Repository/` — Interfaces extending `MongoRepository` for database operations
* `Controller/` — REST endpoints handling incoming requests and JSON responses

## Setup Instructions

### 1. Prerequisites

Ensure you have:

* JDK 25
* MongoDB installed and running

### 2. Clone the Repository

```bash
git clone https://github.com/nihalnm66/FreshMart-Spring-Boot.git
cd FreshMart-Spring-Boot
```

### 3. Configure Database

Update `src/main/resources/application.properties` with your MongoDB connection string:

```properties
spring.data.mongodb.uri=mongodb://localhost:27017/your_database_name
```

### 4. Run the Application

```bash
mvn spring-boot:run
```

## Future Scope & Planned Enhancements

* **Security & Authentication:** Integration of Spring Security with JWT (JSON Web Tokens) to support Role-Based Access Control (RBAC) for Admin and Cashier profiles.
* **Data Analytics:** Integration with reporting tools to provide real-time sales forecasting and inventory turnover metrics.
* **Audit Logging:** Implementation of detailed transaction history logging for improved accountability and record-keeping.

## Software Testing & Quality Assurance

Performed manual functional testing of the FreshMart billing
and inventory management system.

| Test Case | Result |
|---|---|
| Valid purchase and billing | Pass |
| Exact available stock quantity | Pass |
| Insufficient stock validation | Pass |
| Multiple-item transaction validation | Pass |
| Low-stock boundary value analysis | Pass |
| Invoice retrieval using phone number | Pass |

### Testing Summary

- Manual test cases executed: 6
- Passed: 6
- Failed: 0
- Pass rate for tested scenarios: 100%
- Screenshot evidence: 20

### Testing Techniques

- Manual Functional Testing
- Positive and Negative Testing
- Boundary Value Analysis
- Inventory Consistency Validation
- Test Case Documentation

### Testing Documentation

[View Manual Testing Report with Screenshot Evidence (PDF)](FreshMart%20Manual%20Test%20Report.pdf)

**Manual Testing Performed By:** Krithi U Kotian
