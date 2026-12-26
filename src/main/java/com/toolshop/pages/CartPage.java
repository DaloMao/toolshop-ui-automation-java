package com.toolshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {
    public static final String URL = BASE_URL + "/#/checkout";

    private static final By PRODUCT_TITLE = By.cssSelector("[data-test='product-title']");
    private static final By PRODUCT_QUANTITY = By.cssSelector("[data-test='product-quantity']");
    private static final By LINE_PRICE = By.cssSelector("[data-test='line-price']");
    private static final By CART_TOTAL = By.cssSelector("[data-test='cart-total']");
    private static final By REMOVE_BUTTON = By.cssSelector("a.btn.btn-danger");
    private static final By CART_ROWS = By.cssSelector("table tbody tr");
    private static final By CART_QUANTITY_BADGE = By.cssSelector("[data-test='cart-quantity']");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void waitUntilLoaded() {
        waitForUrlToBe(URL);
        waitForVisible(PRODUCT_TITLE);
    }

    public int getQuantity() {
        String value = waitForVisible(PRODUCT_QUANTITY).getAttribute("value");
        return Integer.parseInt(value);
    }

    public void updateQuantity(int newQuantity) {
        waitForVisible(PRODUCT_QUANTITY).sendKeys(
                Keys.chord(Keys.CONTROL, "a"),
                String.valueOf(newQuantity),
                Keys.ENTER
        );
        wait.until(ExpectedConditions.textToBe(CART_QUANTITY_BADGE, String.valueOf(newQuantity)));
    }

    public double getLinePrice() {
        return parsePrice(getText(LINE_PRICE));
    }

    public double getCartTotal() {
        return parsePrice(getText(CART_TOTAL));
    }

    public void removeFirstItem() {
        click(REMOVE_BUTTON);
    }

    public int getItemCount() {
        return driver.findElements(CART_ROWS).size();
    }

    public boolean isCartBadgeVisible() {
        return isVisible(CART_QUANTITY_BADGE);
    }

    private double parsePrice(String rawPrice) {
        return Double.parseDouble(rawPrice.replace("$", "").trim());
    }
}
