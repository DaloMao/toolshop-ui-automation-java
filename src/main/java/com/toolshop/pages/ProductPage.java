package com.toolshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {
    private static final By PRODUCT_NAME = By.cssSelector("[data-test='product-name']");
    private static final By PRODUCT_PRICE = By.cssSelector("[data-test='unit-price']");
    private static final By CATEGORY_BADGE = By.cssSelector("[aria-label='category']");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public void waitUntilLoaded() {
        waitForUrlContains("/#/product/");
        waitForVisible(PRODUCT_NAME);
    }

    public String getName() {
        return getText(PRODUCT_NAME);
    }

    public double getPrice() {
        return Double.parseDouble(getText(PRODUCT_PRICE));
    }

    public String getCategory() {
        return getText(CATEGORY_BADGE);
    }
}
