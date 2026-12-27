# Toolshop UI Test Automation (Java + Selenium)

Automated UI testing and QA documentation project for the **Practice Software Testing (Toolshop)** e-commerce web application ([with-bugs.practicesoftwaretesting.com](https://with-bugs.practicesoftwaretesting.com)).

The project demonstrates a full QA workflow: designing test cases by module, automating them in Java with Selenium WebDriver and Page Object Model, documenting verified defects, and producing a traceable test execution report.

## Tech Stack

- **Language:** Java 21
- **UI Automation:** Selenium WebDriver 4
- **Test Framework:** JUnit 6
- **Build Tool:** Maven

## Project Structure

```text
toolshop-ui-automation-java/
├── docs/
│   ├── test-cases.md              # 3 test suites (17 test cases)
│   ├── bug-reports.md             # 8 documented defects with logs, severity & priority
│   └── test-summary-report.md     # Execution metrics, traceability matrix & release verdict
├── src/
│   ├── main/java/com/toolshop/pages/
│   │   ├── BasePage.java          # Shared WebDriverWait wrappers and base URL
│   │   ├── LoginPage.java         # Authentication page object
│   │   ├── AccountPage.java       # User account & logout page object
│   │   ├── HomePage.java          # Catalog search, filtering & sorting page object
│   │   ├── ProductPage.java       # Product details & add-to-cart page object
│   │   └── CartPage.java          # Shopping cart & checkout table page object
│   └── test/java/com/toolshop/
│       ├── BaseTest.java          # WebDriver lifecycle
│       ├── AuthTest.java          # Suite 1: Authentication (6 tests)
│       ├── CatalogTest.java       # Suite 2: Catalog (6 tests)
│       └── CartTest.java          # Suite 3: Shopping Cart (5 tests)
├── pom.xml
├── .gitignore
└── README.md
```

## QA Documentation

- [Test Suites & Test Cases](docs/test-cases.md) — 17 structured test cases across Authentication, Catalog, and Shopping Cart.
- [Bug Reports](docs/bug-reports.md) — 8 verified defects found on the `with-bugs` environment, linked to test cases and failure logs.
- [Test Summary Report](docs/test-summary-report.md) — Pass/Fail metrics, full traceability matrix, defect breakdown, and Go/No-Go recommendation.

## Latest Test Run Summary

| Test Suite | Total | Passed | Failed | Defects Found |
| :--- | :---: | :---: | :---: | :--- |
| Suite 1: Authentication | 6 | 3 | 3 | BUG-01, BUG-02, BUG-03 |
| Suite 2: Catalog | 6 | 3 | 3 | BUG-04, BUG-05 |
| Suite 3: Shopping Cart | 5 | 1 | 4 | BUG-06, BUG-07, BUG-08 |
| **Total** | **17** | **7** | **10** | **8 Open Defects** |

> All 10 test failures correspond to verified application defects on the `with-bugs` environment (0 flaky failures).

## Key Practices Applied

- **Page Object Model (POM):** Page locators and UI interactions live in `src/main/java/com/toolshop/pages`; test assertions live exclusively in `src/test/java/com/toolshop`.
- **Stable Locators:** Prioritizes `data-test` attributes via CSS selectors over brittle XPaths.
- **Explicit Waits Only:** Uses `WebDriverWait` and `ExpectedConditions` without `Thread.sleep()` or mixed implicit/explicit waits.
- **Headless Execution:** Runs Chrome with `--headless=new` and fixed `--window-size=1920,1080` viewport for consistent, CI-friendly execution.

## How to Run

### Prerequisites
- Java 21+
- Maven (or IntelliJ IDEA bundled Maven)
- Google Chrome installed

### Run All Tests via Maven
```bash
mvn clean test
```

### Run a Single Test Suite
```bash
mvn test -Dtest=AuthTest
mvn test -Dtest=CatalogTest
mvn test -Dtest=CartTest
```
