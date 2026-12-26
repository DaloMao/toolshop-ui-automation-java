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

## Catalog

### BUG-04: Missing "There are no products found." message when search returns no results

| Field | Details |
| :--- | :--- |
| **Environment** | Windows 11 (10.0, amd64), Google Chrome 159.0.8154.113, Java 21.0.12.1, Selenium 4.54.0, JUnit 6.1.3 |
| **Related Test Case** | TC-CAT-02 |
| **Preconditions** | User is on `/#/`.<br>Product catalog is loaded. |
| **Steps to Reproduce** | 1. Enter `NonExistentTool12345` into the Search field.<br>2. Click Search. |
| **Expected Result** | No product cards are displayed, and empty state message `"There are no products found."` (`[data-test='no-results']`) is displayed. |
| **Actual Result** | No product cards are displayed, but `[data-test='no-results']` with `"There are no products found."` is not rendered (only `"0 products found for 'NonExistentTool12345'"` is shown). |
| **Attachments** | `org.openqa.selenium.TimeoutException: Expected condition failed: waiting for visibility of element found by By.cssSelector: [data-test='no-results'], NoSuchElementException` (`CatalogTest.shouldShowEmptyStateWhenProductNotFound:48`) |
| **Severity** | Minor |
| **Priority** | Low |
| **Status** | Open |

### BUG-05: Price sorting options are inverted in the catalog Sort dropdown

| Field | Details |
| :--- | :--- |
| **Environment** | Windows 11 (10.0, amd64), Google Chrome 159.0.8154.113, Java 21.0.12.1, Selenium 4.54.0, JUnit 6.1.3 |
| **Related Test Case** | TC-CAT-03, TC-CAT-04 |
| **Preconditions** | User is on `/#/`.<br>Product catalog is loaded. |
| **Steps to Reproduce** | 1. Select `Price (Low - High)` from the Sort dropdown and observe product prices.<br>2. Select `Price (High - Low)` from the Sort dropdown and observe product prices. |
| **Expected Result** | `Price (Low - High)` orders products by price ascending; `Price (High - Low)` orders products by price descending. |
| **Actual Result** | `Price (Low - High)` orders products descending (`[125.23, 119.24, ..., 46.5]`); `Price (High - Low)` orders products ascending (`[4.92, 9.17, ..., 13.96]`). |
| **Attachments** | `org.opentest4j.AssertionFailedError: Prices are not sorted ascending: [125.23, 119.24, 100.79, 80.19, 73.59, 66.54, 58.48, 48.41, 46.5]` (`CatalogTest.shouldSortProductsByPriceLowToHigh:59`)<br>`org.opentest4j.AssertionFailedError: Prices are not sorted descending: [4.92, 9.17, 11.14, 11.48, 12.01, 12.18, 12.58, 13.41, 13.96]` (`CatalogTest.shouldSortProductsByPriceHighToLow:74`) |
| **Severity** | Major |
| **Priority** | Medium |
| **Status** | Open |

## Shopping Cart

### BUG-06: Error toast "Oeps, something went wrong." is displayed when adding a product to the cart

| Field | Details |
| :--- | :--- |
| **Environment** | Windows 11 (10.0, amd64), Google Chrome 159.0.8154.113, Java 21.0.12.1, Selenium 4.54.0, JUnit 6.1.3 |
| **Related Test Case** | TC-CART-01 |
| **Preconditions** | User is on `/#/product/1`.<br>Product is in stock.<br>Shopping cart is empty. |
| **Steps to Reproduce** | 1. Click Add to cart. |
| **Expected Result** | Success toast `"Product added to shopping cart."` is displayed, and the cart badge updates to `1`. |
| **Actual Result** | Cart badge updates to `1`, but a red error toast `"Oeps, something went wrong."` is displayed instead of a confirmation message. |
| **Attachments** | `org.opentest4j.AssertionFailedError: Expected :Product added to shopping cart. / Actual :Oeps, something went wrong.` (`CartTest.shouldAddProductToCart:24`) |
| **Severity** | Minor |
| **Priority** | Medium |
| **Status** | Open |

### BUG-07: Line total displays "$00.00" instead of calculated item subtotal in the shopping cart

| Field | Details |
| :--- | :--- |
| **Environment** | Windows 11 (10.0, amd64), Google Chrome 159.0.8154.113, Java 21.0.12.1, Selenium 4.54.0, JUnit 6.1.3 |
| **Related Test Case** | TC-CART-02, TC-CART-03 |
| **Preconditions** | User is on `/#/product/1` (unit price `$14.15`).<br>Shopping cart is empty. |
| **Steps to Reproduce** | 1. Set quantity to `3` and click Add to cart.<br>2. Open `/#/checkout` and check the line total.<br>3. Change product quantity to `2` and press Enter. |
| **Expected Result** | Line total displays `$42.45` for quantity `3` and recalculates to `$28.30` for quantity `2` (matching cart total). |
| **Actual Result** | Cart total calculates correctly (`$42.45` and `$28.30`), but line total (`[data-test='line-price']`) remains `$00.00` in both cases. |
| **Attachments** | `org.opentest4j.AssertionFailedError: Expected :42.45 / Actual :0.0` (`CartTest.shouldAddMultipleUnitsToCart:41`)<br>`org.opentest4j.AssertionFailedError: Expected :28.3 / Actual :0.0` (`CartTest.shouldUpdateProductQuantityInCart:57`) |
| **Severity** | Major |
| **Priority** | High |
| **Status** | Open |

### BUG-08: Remove button does not delete a product from the shopping cart

| Field | Details |
| :--- | :--- |
| **Environment** | Windows 11 (10.0, amd64), Google Chrome 159.0.8154.113, Java 21.0.12.1, Selenium 4.54.0, JUnit 6.1.3 |
| **Related Test Case** | TC-CART-04 |
| **Preconditions** | One product is in the shopping cart.<br>User is on `/#/checkout`. |
| **Steps to Reproduce** | 1. Click the Remove button (`a.btn.btn-danger`) next to the product. |
| **Expected Result** | Product is removed from the cart, and the cart icon badge is no longer displayed. |
| **Actual Result** | Clicking the Remove button has no effect; the product row and cart badge remain unchanged. |
| **Attachments** | `org.opentest4j.AssertionFailedError: Expected :0 / Actual :1` (`CartTest.shouldRemoveProductFromCart:69`) |
| **Severity** | Major |
| **Priority** | High |
| **Status** | Open |


