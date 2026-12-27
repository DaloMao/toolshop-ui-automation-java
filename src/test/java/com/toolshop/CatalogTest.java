package com.toolshop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.toolshop.pages.HomePage;
import com.toolshop.pages.ProductPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

class CatalogTest extends BaseTest {
    private HomePage homePage;

    @BeforeEach
    void openHomePage() {
        homePage = new HomePage(driver).open();
    }

    @DisplayName("TC-CAT-01: Search for an existing product")
    @Test
    void shouldFindExistingProductBySearch() {
        String query = "Hammer";

        homePage.search(query);
        List<String> productNames = homePage.getProductNames();

        assertFalse(productNames.isEmpty(), "Expected at least one product in search results");
        for (String name : productNames) {
            assertTrue(
                    name.toLowerCase().contains(query.toLowerCase()),
                    "Product name '" + name + "' does not contain search query '" + query + "'"
            );
        }
    }

    @DisplayName("TC-CAT-02: Search for a non-existent product")
    @Test
    void shouldShowEmptyStateWhenProductNotFound() {
        String query = "NonExistentTool12345";

        homePage.search(query);

        assertEquals(0, homePage.getProductCount());
        assertEquals("There are no products found.", homePage.getNoResultsMessage());
    }

    @DisplayName("TC-CAT-03: Sort products by price from low to high")
    @Test
    void shouldSortProductsByPriceLowToHigh() {
        homePage.sortBy("Price (Low - High)");
        List<BigDecimal> prices = homePage.getProductPrices();

        assertTrue(prices.size() > 1, "Expected multiple products to verify sorting");
        for (int i = 0; i < prices.size() - 1; i++) {
            assertTrue(
                    prices.get(i).compareTo(prices.get(i + 1)) <= 0,
                    "Prices are not sorted ascending: " + prices
            );
        }
    }

    @DisplayName("TC-CAT-04: Sort products by price from high to low")
    @Test
    void shouldSortProductsByPriceHighToLow() {
        homePage.sortBy("Price (High - Low)");
        List<BigDecimal> prices = homePage.getProductPrices();

        assertTrue(prices.size() > 1, "Expected multiple products to verify sorting");
        for (int i = 0; i < prices.size() - 1; i++) {
            assertTrue(
                    prices.get(i).compareTo(prices.get(i + 1)) >= 0,
                    "Prices are not sorted descending: " + prices
            );
        }
    }

    @DisplayName("TC-CAT-05: Filter products by category")
    @Test
    void shouldFilterProductsByCategory() {
        String category = "Pliers";

        homePage.filterByCategory(category);
        List<String> productNames = homePage.getProductNames();

        assertFalse(productNames.isEmpty(), "Expected at least one product in " + category + " category");

        ProductPage productPage = homePage.openFirstProduct();
        assertEquals(category, productPage.getCategory());
    }

    @DisplayName("TC-CAT-06: Open product details page from catalog")
    @Test
    void shouldOpenProductDetailsWithMatchingNameAndPrice() {
        String expectedName = homePage.getFirstProductName();
        BigDecimal expectedPrice = homePage.getFirstProductPrice();

        ProductPage productPage = homePage.openFirstProduct();

        assertTrue(productPage.getCurrentUrl().contains("/#/product/"));
        assertEquals(expectedName, productPage.getName());
        assertEquals(expectedPrice, productPage.getPrice());
    }
}
