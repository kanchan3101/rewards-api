# Rewards API Application

## Overview

This project is a Spring Boot REST API application that calculates customer reward points based on customer transactions.

Customers earn reward points according to the following rules:

* 2 points for every dollar spent over $100
* 1 point for every dollar spent between $50 and $100

The application calculates:

* Monthly reward points
* Total reward points
* Rewards within a date range

---

# Technologies Used

* Java 8
* Spring Boot 2.7.18
* Spring Data JPA
* H2 Database
* Maven
* REST APIs
* JUnit
* MockMvc

---

# Project Architecture

The project follows proper layered architecture:

```text id="x2"
controller
service
service.impl
repository
entity
dto.request
dto.response
exception
util
```

---

# Features Implemented

## Core Features

* Reward points calculation
* Monthly reward aggregation
* Total reward calculation
* REST APIs
* H2 in-memory database

## Additional Features

* Global exception handling
* Input validation
* DTO usage
* Proper layered architecture
* Logging support
* Date range filtering
* Unit testing support
* Clean code structure

---

# Reward Calculation Logic

## Formula

* Purchases over $100:

    * 2 points per dollar over 100
* Purchases between $50 and $100:

    * 1 point per dollar

## Example

Transaction Amount = $120

Calculation:

* First $50 → 0 points
* Next $50 → 50 points
* Remaining $20 → 40 points

Total Reward Points = 90

---

# API Endpoints

## 1. Get All Rewards

```http id="x3"
GET /api/rewards
```

### Sample Response

```json id="x4"
[
  {
    "customerId": 1,
    "customerName": "Kanchan",
    "monthlyRewards": [
      {
        "month": "MARCH",
        "points": 90
      },
      {
        "month": "APRIL",
        "points": 25
      }
    ],
    "totalRewards": 115
  }
]
```

---

## 2. Get Rewards By Date Range

```http id="x5"
GET /api/rewards/date-range?startDate=2026-03-01&endDate=2026-05-30
```

---

# How To Run The Application

## Prerequisites

Install:

* Java 8 or Java 17
* Maven

---

## Steps To Run

### 1. Clone Repository

```bash id="x6"
git clone <repository-url>
```

### 2. Navigate To Project

```bash id="x7"
cd rewards-api
```

### 3. Build Project

```bash id="x8"
mvn clean install
```

### 4. Run Application

```bash id="x9"
mvn spring-boot:run
```

---

# Access URLs

## Rewards API

```text id="x10"
http://localhost:8081/api/rewards
```

## H2 Console

```text id="x11"
http://localhost:8081/h2-console
```

---

# H2 Database Configuration

| Property | Value              |
| -------- | ------------------ |
| JDBC URL | jdbc:h2:mem:testdb |
| Username | sa                 |
| Password | (empty)            |

---

# Testing

Run all test cases:

```bash id="x12"
mvn test
```

---

# Assumptions

* Reward points are calculated per transaction
* Transactions are grouped monthly
* H2 in-memory database is used
* Dates are provided in YYYY-MM-DD format

---

# Future Enhancements

* Swagger/OpenAPI integration
* Pagination and sorting
* Authentication & Authorization
* Docker support
* MySQL/PostgreSQL integration
* CI/CD pipeline
* Caching support

---

# Author

Kanchan Tekade
