# Bug Reports

**Base URL:** https://with-bugs.practicesoftwaretesting.com

## Authentication

### BUG-01: Navbar displays "User Data not found" instead of user name after login

| Field | Details |
| :--- | :--- |
| **Environment** | Windows 11 (10.0, amd64), Google Chrome 159.0.8154.113, Java 21.0.12.1, Selenium 4.54.0, JUnit 6.1.3 |
| **Related Test Case** | TC-AUTH-01 |
| **Preconditions** | User account exists (`customer2@practicesoftwaretesting.com` / `welcome01`).<br>User is not logged in.<br>User is on `/#/auth/login`. |
| **Steps to Reproduce** | 1. Enter `customer2@practicesoftwaretesting.com` into Email field.<br>2. Enter `welcome01` into Password field.<br>3. Click Login. |
| **Expected Result** | User is redirected to `/#/account`, and the navbar displays the logged-in user name (`"Jack Howe"`). |
| **Actual Result** | User is redirected to `/#/account`, but the navbar displays `"User Data not found"` instead of the user name. |
| **Attachments** | `org.opentest4j.AssertionFailedError: Expected :Jack Howe / Actual :User Data not found` (`AuthTest.shouldLoginWithValidCredentials:33`) |
| **Severity** | Minor |
| **Priority** | Medium |
| **Status** | Open |

### BUG-02: Missing field-level validation messages when submitting empty login form

| Field | Details |
| :--- | :--- |
| **Environment** | Windows 11 (10.0, amd64), Google Chrome 159.0.8154.113, Java 21.0.12.1, Selenium 4.54.0, JUnit 6.1.3 |
| **Related Test Case** | TC-AUTH-04 |
| **Preconditions** | User is not logged in.<br>User is on `/#/auth/login`. |
| **Steps to Reproduce** | 1. Leave Email field empty.<br>2. Leave Password field empty.<br>3. Click Login. |
| **Expected Result** | Validation errors `"E-mail is required."` and `"Password is required."` are displayed for the empty fields. |
| **Actual Result** | Generic error `"Invalid email or password"` is displayed; field-level validation messages are not shown. |
| **Attachments** | `org.openqa.selenium.TimeoutException: Expected condition failed: waiting for visibility of element found by By.cssSelector: [data-test='email-error'], NoSuchElementException` (`AuthTest.shouldFailLoginWithEmptyFields:60`) |
| **Severity** | Minor |
| **Priority** | Low |
| **Status** | Open |

### BUG-03: Missing email format validation on login form

| Field | Details |
| :--- | :--- |
| **Environment** | Windows 11 (10.0, amd64), Google Chrome 159.0.8154.113, Java 21.0.12.1, Selenium 4.54.0, JUnit 6.1.3 |
| **Related Test Case** | TC-AUTH-05 |
| **Preconditions** | User is not logged in.<br>User is on `/#/auth/login`. |
| **Steps to Reproduce** | 1. Enter `invalid-email-format` into Email field.<br>2. Enter `welcome01` into Password field.<br>3. Click Login. |
| **Expected Result** | Validation error `"E-mail format is invalid."` is displayed for the Email field. |
| **Actual Result** | Generic error `"Invalid email or password"` is displayed; email format validation message is not shown. |
| **Attachments** | `org.openqa.selenium.TimeoutException: Expected condition failed: waiting for visibility of element found by By.cssSelector: [data-test='email-error'], NoSuchElementException` (`AuthTest.shouldFailLoginWithInvalidEmailFormat:70`) |
| **Severity** | Minor |
| **Priority** | Low |
| **Status** | Open |
