# SauceDemo Task — BDD Framework with Cucumber

A comprehensive test automation framework built with Java, Cucumber BDD, and Selenium WebDriver, implementing the Page Object Model design pattern.

## 👤 Author

**Janine Daniels**  
Test Automation Engineer  
[janine.daniels@hotmail.com](mailto:janine.daniels@hotmail.com)

## 🚀 Getting Started

### Prerequisites

To use this framework, ensure you have the following installed:

- **Java 11** or later (Java 17 or Java 21 LTS recommended)
- **Maven 3.6.3** or later (Maven 3.9.11 is the latest stable version)
- **Chrome** or **Firefox** browser (latest versions recommended)

### Installing Dependencies

Open a terminal inside the project root and run:

```bash
mvn clean
mvn verify
```

## 🚀 Running the Tests with CukesRunner

1. Open the project in IntelliJ IDEA
2. Navigate to the `CukesRunner` class
3. Edit the tag inside `@CucumberOptions` if needed
4. Click the **Run** button

## 📋 Framework Overview

### Key Features

- **Programming Language:** Java
- **Build Tool:** Maven
- **Test Orchestration:** Cucumber-JUnit + Cucumber Runner
- **Feature File Connection:** Glue keywords linking feature files and step definitions
- **Reporting:** HTML & JSON reports
- **POM Design Pattern** for maintainability
- **Singleton WebDriver** for browser management
- **Hooks** for setup and teardown
- **Reusable Utilities** (Driver, BrowserUtils, ConfigurationReader)
- **Tag-based test execution**

## 🏗️ Framework Architecture

### Cucumber (BDD)

- Feature files written in **Gherkin** syntax
- **Location:** `src/test/resources/features`

### Page Object Model (POM)

- Dedicated classes for each page
- Elements stored centrally
- Initialization via `PageFactory.initElements()`

### Utilities Package

Contains essential utility classes:

- **Driver** - WebDriver management
- **BrowserUtils** - Common browser operations
- **ConfigurationReader** - Configuration file handling

### Hooks

- Executes before and after each scenario
- Manages browser lifecycle & screenshots

### Step Definitions

- Maps Gherkin steps to Java code
- Contains the actual test automation logic

## 📸 Screenshot Capture

If enabled, failed scenarios automatically generate screenshots for debugging purposes.

## ✅ Assertions

- Uses **JUnit assertions**
- Validates expected vs actual values

## 🏷️ Tags

Examples of available tags:

- `@wip` - Work in progress
- `@regression` - Regression test suite
- `@smoke` - Smoke test suite

Tags are used to group and run selected tests efficiently.

## 📁 Project Structure

```
project-root/
├── src/
│   ├── main/
│   └── test/
│       ├── java/
│       │   ├── pages/          # Page Object classes
│       │   ├── step_definitions/ # Step definition classes
│       │   ├── runners/        # CukesRunner class
│       │   └── utilities/      # Utility classes
│       └── resources/
│           └── features/       # Gherkin feature files
├── pom.xml
└── README.md
```

## 🔧 Configuration

Configure your test execution by:

1. Editing `@CucumberOptions` in the `CukesRunner` class
2. Specifying tags to include/exclude tests
3. Setting up properties in configuration files

---

**Happy Testing! 🎯**
