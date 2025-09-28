# Player Controller API Test Automation Framework

A robust test automation framework for testing Player Controller API built with Java, TestNG, and RestAssured.

## Features

- **API Testing**: Comprehensive test coverage for CRUD operations
- **Allure Reporting**: Detailed test execution reports
- **Configuration Management**: Externalized configuration using properties
- **Data Factory**: Test data generation utilities
- **Logging**: Built-in logging with SLF4J

## Prerequisites

- Java 11 or higher
- Maven 3.6.0 or higher
- Allure Commandline (for report generation)

## Project Structure

```
src/test/java/com/playercontroller/
├── client/           # API client implementation
├── config/           # Configuration management
├── models/           # Request/Response models
├── tests/            # Test classes
└── utils/            # Utility classes and helpers
```

## Setup

1. Clone the repository
2. Install dependencies:
   ```bash
   mvn clean install
   ```

## Running Tests

Run all tests:
```bash
mvn clean test
```

Generate Allure report:
```bash
allure serve target/allure-results
```

## Configuration

Edit `src/test/resources/config.properties` to configure:
- Base URL
- Test timeouts
- User credentials
- Test data parameters

## Best Practices

1. **Test Data**
   - Use `TestDataFactory` for generating test data
   - Keep test data independent and isolated

2. **Assertions**
   - Use appropriate assertion methods
   - Add descriptive assertion messages

3. **Logging**
   - Use `logger` for important test steps
   - Keep logs clean and meaningful
