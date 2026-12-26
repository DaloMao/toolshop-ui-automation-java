# Test Summary Report

## 1. Execution Overview

| Field | Details |
| :--- | :--- |
| **Application Under Test** | Toolshop (`https://with-bugs.practicesoftwaretesting.com`) |
| **Execution Date** | 2026-12-26 |
| **Environment** | Windows 11 (10.0, amd64), Google Chrome 159.0.8154.113, Java 21.0.12.1, Selenium 4.54.0, JUnit 6.1.3 |
| **Total Execution Time** | ~49 seconds |

## 2. Results Summary by Suite

| Test Suite | Total | Passed | Failed | Pass Rate |
| :--- | :---: | :---: | :---: | :---: |
| Suite 1: Authentication (`AuthTest`) | 6 | 3 | 3 | 50.0% |
| Suite 2: Catalog (`CatalogTest`) | 6 | 3 | 3 | 50.0% |
| Suite 3: Shopping Cart (`CartTest`) | 5 | 1 | 4 | 20.0% |
| **Total** | **17** | **7** | **10** | **41.2%** |

> All 10 test failures correspond to verified application defects on the `with-bugs` environment (0 flaky failures).

## 3. Traceability Matrix

| Test Case ID | Title | Priority | Status | Linked Defect |
| :--- | :--- | :--- | :--- | :--- |
| TC-AUTH-01 | Successful login with valid credentials | High | Failed | [BUG-01](bug-reports.md#bug-01-navbar-displays-user-data-not-found-instead-of-user-name-after-login) |
| TC-AUTH-02 | Login fails with invalid password | High | Passed | N/A |
| TC-AUTH-03 | Login fails with non-existent email | High | Passed | N/A |
| TC-AUTH-04 | Login fails with empty fields | Medium | Failed | [BUG-02](bug-reports.md#bug-02-missing-field-level-validation-messages-when-submitting-empty-login-form) |
| TC-AUTH-05 | Login fails with invalid email format | Medium | Failed | [BUG-03](bug-reports.md#bug-03-missing-email-format-validation-on-login-form) |
| TC-AUTH-06 | Successful logout | Medium | Passed | N/A |
| TC-CAT-01 | Search for an existing product | High | Passed | N/A |
| TC-CAT-02 | Search for a non-existent product | Medium | Failed | [BUG-04](bug-reports.md#bug-04-missing-there-are-no-products-found-message-when-search-returns-no-results) |
| TC-CAT-03 | Sort products by price from low to high | Medium | Failed | [BUG-05](bug-reports.md#bug-05-price-sorting-options-are-inverted-in-the-catalog-sort-dropdown) |
| TC-CAT-04 | Sort products by price from high to low | Medium | Failed | [BUG-05](bug-reports.md#bug-05-price-sorting-options-are-inverted-in-the-catalog-sort-dropdown) |
| TC-CAT-05 | Filter products by category | High | Passed | N/A |
| TC-CAT-06 | Open product details page from catalog | High | Passed | N/A |
| TC-CART-01 | Add a product to the shopping cart | High | Failed | [BUG-06](bug-reports.md#bug-06-error-toast-oeps-something-went-wrong-is-displayed-when-adding-a-product-to-the-cart) |
| TC-CART-02 | Add multiple units of a product to the shopping cart | High | Failed | [BUG-07](bug-reports.md#bug-07-line-total-displays-0000-instead-of-calculated-item-subtotal-in-the-shopping-cart) |
| TC-CART-03 | Update product quantity in the shopping cart | High | Failed | [BUG-07](bug-reports.md#bug-07-line-total-displays-0000-instead-of-calculated-item-subtotal-in-the-shopping-cart) |
| TC-CART-04 | Remove a product from the shopping cart | High | Failed | [BUG-08](bug-reports.md#bug-08-remove-button-does-not-delete-a-product-from-the-shopping-cart) |
| TC-CART-05 | Add to cart is disabled for an out-of-stock product | Medium | Passed | N/A |

## 4. Defects Summary

Total unique defects logged: **8** (all `Open`).

| Severity | Count | Defects |
| :--- | :---: | :--- |
| Major | 3 | BUG-05, BUG-07, BUG-08 |
| Minor | 5 | BUG-01, BUG-02, BUG-03, BUG-04, BUG-06 |

| Priority | Count | Defects |
| :--- | :---: | :--- |
| High | 2 | BUG-07, BUG-08 |
| Medium | 3 | BUG-01, BUG-05, BUG-06 |
| Low | 3 | BUG-02, BUG-03, BUG-04 |

## 5. Conclusion & Release Recommendation

**Recommendation:** **NO-GO**

The build is not ready for release due to **3 open Major defects**, including **2 High-priority defects** in the Shopping Cart module:
- Users cannot remove items from the shopping cart (`BUG-08`).
- Item line totals display `$00.00` during checkout (`BUG-07`).
- Catalog price sorting produces the opposite order (`BUG-05`).

These issues must be resolved and re-tested before release sign-off.
