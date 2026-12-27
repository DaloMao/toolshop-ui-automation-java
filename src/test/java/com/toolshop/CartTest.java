package com.toolshop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.toolshop.pages.CartPage;
import com.toolshop.pages.ProductPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

class CartTest extends BaseTest {
    private static final int IN_STOCK_PRODUCT_ID = 1;
    private static final int OUT_OF_STOCK_PRODUCT_ID = 4;

    @DisplayName("TC-CART-01: Add a product to the shopping cart")
    @Test
    void shouldAddProductToCart() {
        ProductPage productPage = new ProductPage(driver).open(IN_STOCK_PRODUCT_ID);

        productPage.addToCart();

        assertEquals("1", productPage.getCartBadgeCount());
        assertEquals("Product added to shopping cart.", productPage.getToastMessage());
    }

    @DisplayName("TC-CART-02: Add multiple units of a product to the shopping cart")
    @Test
    void shouldAddMultipleUnitsToCart() {
        ProductPage productPage = new ProductPage(driver).open(IN_STOCK_PRODUCT_ID);
        BigDecimal unitPrice = productPage.getPrice();

        productPage.setQuantity(3);
        productPage.addToCart();
        CartPage cartPage = productPage.openCart();

        BigDecimal expectedTotal = unitPrice.multiply(BigDecimal.valueOf(3));
        assertEquals(CartPage.URL, cartPage.getCurrentUrl());
        assertEquals(3, cartPage.getQuantity());
        assertEquals(expectedTotal, cartPage.getCartTotal());
        assertEquals(expectedTotal, cartPage.getLinePrice());
    }

    @DisplayName("TC-CART-03: Update product quantity in the shopping cart")
    @Test
    void shouldUpdateProductQuantityInCart() {
        ProductPage productPage = new ProductPage(driver).open(IN_STOCK_PRODUCT_ID);
        BigDecimal unitPrice = productPage.getPrice();
        productPage.addToCart();

        CartPage cartPage = productPage.openCart();
        cartPage.updateQuantity(2);

        BigDecimal expectedTotal = unitPrice.multiply(BigDecimal.valueOf(2));
        assertEquals(2, cartPage.getQuantity());
        assertEquals(expectedTotal, cartPage.getCartTotal());
        assertEquals(expectedTotal, cartPage.getLinePrice());
    }

    @DisplayName("TC-CART-04: Remove a product from the shopping cart")
    @Test
    void shouldRemoveProductFromCart() {
        ProductPage productPage = new ProductPage(driver).open(IN_STOCK_PRODUCT_ID);
        productPage.addToCart();

        CartPage cartPage = productPage.openCart();
        cartPage.removeFirstItem();

        assertEquals(0, cartPage.getItemCount());
        assertFalse(cartPage.isCartBadgeVisible());
    }

    @DisplayName("TC-CART-05: Add to cart is disabled for an out-of-stock product")
    @Test
    void shouldDisableAddToCartForOutOfStockProduct() {
        ProductPage productPage = new ProductPage(driver).open(OUT_OF_STOCK_PRODUCT_ID);

        assertTrue(productPage.isOutOfStockLabelVisible());
        assertEquals("Out of stock", productPage.getOutOfStockText());
        assertFalse(productPage.isAddToCartEnabled());
    }
}
