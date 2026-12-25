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

## Suite 2: Catalog

### TC-CAT-01: Search for an existing product

| Field | Details |
| :--- | :--- |
| **Priority** | High |
| **Preconditions** | User is on `/#/`.<br>Product catalog is loaded. |
| **Test Data** | Search query: `Hammer` |
| **Steps** | 1. Enter search query into the Search field.<br>2. Click Search. |
| **Expected Result** | Search results are displayed.<br>All displayed product titles contain `"Hammer"`. |

### TC-CAT-02: Search for a non-existent product

| Field | Details |
| :--- | :--- |
| **Priority** | Medium |
| **Preconditions** | User is on `/#/`.<br>Product catalog is loaded. |
| **Test Data** | Search query: `NonExistentTool12345` |
| **Steps** | 1. Enter search query into the Search field.<br>2. Click Search. |
| **Expected Result** | No product cards are displayed.<br>Empty state message `"There are no products found."` is displayed. |

### TC-CAT-03: Sort products by price from low to high

| Field | Details |
| :--- | :--- |
| **Priority** | Medium |
| **Preconditions** | User is on `/#/`.<br>Product catalog is loaded. |
| **Test Data** | Sort option: `Price (Low - High)` |
| **Steps** | 1. Select sort option from the Sort dropdown. |
| **Expected Result** | Displayed products are ordered by price in ascending order (each product price is less than or equal to the next). |

### TC-CAT-04: Sort products by price from high to low

| Field | Details |
| :--- | :--- |
| **Priority** | Medium |
| **Preconditions** | User is on `/#/`.<br>Product catalog is loaded. |
| **Test Data** | Sort option: `Price (High - Low)` |
| **Steps** | 1. Select sort option from the Sort dropdown. |
| **Expected Result** | Displayed products are ordered by price in descending order (each product price is greater than or equal to the next). |

### TC-CAT-05: Filter products by category

| Field | Details |
| :--- | :--- |
| **Priority** | High |
| **Preconditions** | User is on `/#/`.<br>Product catalog is loaded. |
| **Test Data** | Category: `Pliers` |
| **Steps** | 1. Select the category checkbox in the left filter panel. |
| **Expected Result** | Product list updates to display only products belonging to the selected category.<br>At least one product card is displayed. |

### TC-CAT-06: Open product details page from catalog

| Field | Details |
| :--- | :--- |
| **Priority** | High |
| **Preconditions** | User is on `/#/`.<br>Product catalog is loaded. |
| **Test Data** | N/A |
| **Steps** | 1. Note the title and price of the first product card.<br>2. Click the first product card. |
| **Expected Result** | User is redirected to `/#/product/{id}`.<br>Displayed product title and price match the values from the catalog card. |
