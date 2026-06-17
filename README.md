# BFHL REST API

## Overview

A robust, production-ready Spring Boot 3 REST API built for the Bajaj Finserv Health Limited (BFHL) campus hiring assignment. It accepts mixed input data, accurately classifies each element (numbers, alphabets, special characters, alphanumerics), and returns comprehensive analytics.

## Features

- POST /bfhl
- GET /health
- Duplicate detection
- Alphanumeric extraction
- Number analytics
- Alphabet analytics
- Frequency counting
- Vowel counting
- Validation
- Exception handling
- Logging
- Unit testing

## Architecture

Controller
↓
Service Interface
↓
Service Implementation
↓
DTOs
↓
Exception Handler

## Tech Stack

- Java 17+
- Spring Boot 3.4.1
- Maven
- JUnit 5
- Mockito
- MockMvc

## API Endpoints

### POST /bfhl

**Sample Request:**
```json
{
  "data": ["10", "-3", "25.5", "A", "xyz", "$", "#", "A1B2", "Test123", "A"]
}
```

**Sample Response:**
```json
{
  "is_success": true,
  "request_id": "req-123",
  "odd_numbers": ["-3", "1", "123"],
  "even_numbers": ["10", "2"],
  "alphabets": ["A", "XYZ", "A", "B", "TEST"],
  "special_characters": ["$", "#"],
  "sum": 158.5,
  "largest_number": "123",
  "smallest_number": "-3",
  "alphabet_count": 5,
  "number_count": 6,
  "special_character_count": 2,
  "contains_duplicates": true,
  "unique_element_count": 9,
  "sorted_numbers": ["-3", "1", "2", "10", "25.5", "123"],
  "vowel_count": 3,
  "alphabet_frequency": {
    "A": 3,
    "B": 1,
    "E": 1,
    "S": 1,
    "T": 2,
    "X": 1,
    "Y": 1,
    "Z": 1
  },
  "longest_alphabetic_value": "TEST",
  "shortest_alphabetic_value": "A",
  "processing_time_ms": 5,
  "summary": {
    "total_elements_received": 10,
    "valid_elements_processed": 9,
    "invalid_elements_ignored": 0
  }
}
```

### GET /health

**Sample Response:**
```json
{
  "status": "UP"
}
```

## Running Locally

**Build commands:**
```bash
.\mvnw.cmd clean package
```

**Run commands:**
```bash
.\mvnw.cmd spring-boot:run
```

## Testing

**How to run tests:**
```bash
.\mvnw.cmd test
```

## Complexity Analysis

**Main Processing:**
O(n) - Single pass through the input array.

**Sorting:**
O(m log m) - Standard sort applied only to extracted numerical values.

## Design Decisions

- **Why Service Layer:** Follows the Dependency Inversion Principle, decoupling business logic from the HTTP layer for easier unit testing.
- **Why HashSet:** Provides O(1) average time complexity for duplicate detection instead of an O(N) array scan.
- **Why TreeMap:** Automatically sorts alphabet frequencies natively without an explicit extra sort step.
- **Why DTOs:** Explicit mapping of JSON requests/responses (with snake_case) without exposing domain models, ensuring pure separation of concerns.
- **Why Global Exception Handler:** Using `@RestControllerAdvice` centralizes error formatting (HTTP 400s and 500s) and keeps the controllers clean.

## Author

Harshal Pawar
