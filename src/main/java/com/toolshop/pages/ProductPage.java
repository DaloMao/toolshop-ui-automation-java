package com.toolshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.math.BigDecimal;

public class ProductPage extends BasePage {
    private static final By PRODUCT_NAME = By.cssSelector("[data-test='product-name']");
    private static final By PRODUCT_PRICE = By.cssSelector("[data-test='unit-price']");
    private static final By CATEGORY_BADGE = By.cssSelector("[aria-label='category']");
    private static final By QUANTITY_INPUT = By.cssSelector("[data-test='quantity']");
    private static final By ADD_TO_CART_BUTTON = By.cssSelector("[data-test='add-to-cart']");
    private static final By OUT_OF_STOCK_LABEL = By.cssSelector("[data-test='out-of-stock']");
    private static final By TOAST_MESSAGE = By.cssSelector("[role='alert'] .toast-body");
    private static final By NAV_CART = By.cssSelector("[data-test='nav-cart']");
    private static final By CART_QUANTITY = By.cssSelector("[data-test='cart-quantity']");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public ProductPage open(int productId) {
        driver.get(BASE_URL + "/#/product/" + productId);
        waitUntilLoaded();
        return this;
    }

    public void waitUntilLoaded() {
        waitForUrlContains("/#/product/");
        waitForVisible(PRODUCT_NAME);
    }

    public String getName() {
        return getText(PRODUCT_NAME);
    }

    public BigDecimal getPrice() {
        return parsePrice(getText(PRODUCT_PRICE));
    }

    public String getCategory() {
        return getText(CATEGORY_BADGE);
    }

    public void setQuantity(int quantity) {
        type(QUANTITY_INPUT, String.valueOf(quantity));
    }

    public void addToCart() {
        click(ADD_TO_CART_BUTTON);
        waitForVisible(CART_QUANTITY);
    }

    public String getToastMessage() {
        return getText(TOAST_MESSAGE);
    }

    public String getCartBadgeCount() {
        return getText(CART_QUANTITY);
    }

    public boolean isOutOfStockLabelVisible() {
        return isVisible(OUT_OF_STOCK_LABEL);
    }

    public String getOutOfStockText() {
        return getText(OUT_OF_STOCK_LABEL);
    }

    public boolean isAddToCartEnabled() {
        return waitForVisible(ADD_TO_CART_BUTTON).isEnabled();
    }

    public CartPage openCart() {
        click(NAV_CART);
        CartPage cartPage = new CartPage(driver);
        cartPage.waitUntilLoaded();
        return cartPage;
    }
}
