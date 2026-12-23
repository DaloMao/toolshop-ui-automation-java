# Test Suites & Test Cases

**Base URL:** https://with-bugs.practicesoftwaretesting.com

## Suite 1: Authentication

### TC-AUTH-01: Successful login with valid credentials

| Field | Details |
| :--- | :--- |
| **Priority** | High |
| **Preconditions** | User account exists.<br>User is not logged in.<br>User is on `/#/auth/login`. |
| **Test Data** | Email: `customer2@practicesoftwaretesting.com`<br>Password: `welcome01` |
| **Steps** | 1. Enter Email.<br>2. Enter Password.<br>3. Click Login. |
| **Expected Result** | User is redirected to `/#/account`.<br>Heading My account is displayed.<br>User name appears in the navbar. |

### TC-AUTH-02: Login fails with invalid password

| Field | Details |
| :--- | :--- |
| **Priority** | High |
| **Preconditions** | User account exists.<br>User is not logged in.<br>User is on `/#/auth/login`. |
| **Test Data** | Email: `customer2@practicesoftwaretesting.com`<br>Password: `wrongPassword123` |
| **Steps** | 1. Enter Email.<br>2. Enter Password.<br>3. Click Login. |
| **Expected Result** | User remains on `/#/auth/login`.<br>Error message `"Invalid email or password"` is displayed. |

### TC-AUTH-03: Login fails with non-existent email

| Field | Details |
| :--- | :--- |
| **Priority** | High |
| **Preconditions** | User is not logged in.<br>User is on `/#/auth/login`. |
| **Test Data** | Email: `nonexistent@example.com`<br>Password: `welcome01` |
| **Steps** | 1. Enter Email.<br>2. Enter Password.<br>3. Click Login. |
| **Expected Result** | User remains on `/#/auth/login`.<br>Error message `"Invalid email or password"` is displayed. |

### TC-AUTH-04: Login fails with empty fields

| Field | Details |
| :--- | :--- |
| **Priority** | Medium |
| **Preconditions** | User is not logged in.<br>User is on `/#/auth/login`. |
| **Test Data** | Email: `""` (empty)<br>Password: `""` (empty) |
| **Steps** | 1. Leave Email field empty.<br>2. Leave Password field empty.<br>3. Click Login. |
| **Expected Result** | User remains on `/#/auth/login`.<br>Validation errors `"E-mail is required."` and `"Password is required."` are displayed. |

### TC-AUTH-05: Login fails with invalid email format

| Field | Details |
| :--- | :--- |
| **Priority** | Medium |
| **Preconditions** | User is not logged in.<br>User is on `/#/auth/login`. |
| **Test Data** | Email: `invalid-email-format`<br>Password: `welcome01` |
| **Steps** | 1. Enter Email.<br>2. Enter Password.<br>3. Click Login. |
| **Expected Result** | User remains on `/#/auth/login`.<br>Validation error `"E-mail format is invalid."` is displayed. |

### TC-AUTH-06: Successful logout

| Field | Details |
| :--- | :--- |
| **Priority** | Medium |
| **Preconditions** | User is logged in.<br>User is on `/#/account`. |
| **Test Data** | N/A |
| **Steps** | 1. Click user name in the navbar.<br>2. Click Sign out. |
| **Expected Result** | User is redirected to `/#/auth/login`.<br>Sign in link is displayed in the navbar. |