
# Global Superstore

A web-based inventory management application built using Java and Spring Boot. It allows users to add, view, and update inventory items with input validation and business rules.

## Features

- Add inventory items with category, name, price, discount, and order date.
- View all inventory items.
- Update existing inventory items.
- Validate required fields and prevent negative prices or discounts.
- Ensure item price is not less than its discount.
- Restrict updates based on a five-day date difference rule.
- Display validation messages to users.


## Screenshots

### Add Item Form
![Add Item Form](screenshots/add-item.png)

### Inventory Page
![Inventory Page](screenshots/inventory.png)

### Form Validation
![Form Validation](screenshots/validation.png)


## Tech Stack

- Java 17
- Spring Boot
- Spring MVC
- Thymeleaf
- HTML and CSS
- Maven
- JUnit 5 and Mockito
- Spring Boot Test

## Getting Started

### Prerequisites

- Java 17 or later
- Git

### Run the application

1. Clone the repository:

   ```bash
   git clone YOUR_GITHUB_REPOSITORY_URL
   ```

2. Navigate to the project directory:

   ```bash
   cd global-superstore
   ```

3. Start the application:

   ```powershell
   .\mvnw spring-boot:run
   ```

4. Open the application:

   http://localhost:8080

## Running Tests

Execute the following command:

```powershell
.\mvnw clean test
```

The project currently includes 28 automated tests covering repository operations, service logic, controller behaviour, and application integration.

## Project Structure

```text
src/
├── main/
│   ├── java/com/ltp/globalsuperstore/
│   └── resources/
│       ├── templates/
│       └── static/
└── test/
    └── java/com/ltp/globalsuperstore/
```

## Author

Priyanka Harchandani

- GitHub: https://github.com/Priyanka-Harchandani
- Portfolio: https://priyanka-harchandani.github.io
