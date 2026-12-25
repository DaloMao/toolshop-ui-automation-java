package com.toolshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class HomePage extends BasePage {
    public static final String URL = BASE_URL + "/#/";

    private static final By SEARCH_INPUT = By.cssSelector("[data-test='search-query']");
    private static final By SEARCH_SUBMIT = By.cssSelector("[data-test='search-submit']");
    private static final By SEARCH_COMPLETED = By.cssSelector("[data-test='search_completed']");
    private static final By NO_RESULTS = By.cssSelector("[data-test='no-results']");
    private static final By SORT_DROPDOWN = By.cssSelector("[data-test='sort']");
    private static final By SORTING_COMPLETED = By.cssSelector("[data-test='sorting_completed']");
    private static final By FILTER_COMPLETED = By.cssSelector("[data-test='filter_completed']");
    private static final By PRODUCT_CARDS = By.cssSelector("a.card");
    private static final By PRODUCT_NAMES = By.cssSelector("[data-test='product-name']");
    private static final By PRODUCT_PRICES = By.cssSelector("[data-test='product-price']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        driver.get(URL);
        waitForAllVisible(PRODUCT_CARDS);
        return this;
    }

    public void search(String query) {
        type(SEARCH_INPUT, query);
        click(SEARCH_SUBMIT);
        waitForPresent(SEARCH_COMPLETED);
    }

    public void sortBy(String visibleText) {
        Select sortSelect = new Select(waitForVisible(SORT_DROPDOWN));
        sortSelect.selectByVisibleText(visibleText);
        waitForPresent(SORTING_COMPLETED);
    }

    public void filterByCategory(String categoryName) {
        By categoryCheckbox = By.xpath("//label[normalize-space()='" + categoryName + "']/input");
        click(categoryCheckbox);
        waitForPresent(FILTER_COMPLETED);
    }

    public List<String> getProductNames() {
        List<WebElement> elements = waitForAllVisible(PRODUCT_NAMES);
        List<String> names = new ArrayList<>();
        for (WebElement element : elements) {
            names.add(element.getText().trim());
        }
        return names;
    }

    public List<Double> getProductPrices() {
        List<WebElement> elements = waitForAllVisible(PRODUCT_PRICES);
        List<Double> prices = new ArrayList<>();
        for (WebElement element : elements) {
            String rawPrice = element.getText().replace("$", "").trim();
            prices.add(Double.parseDouble(rawPrice));
        }
        return prices;
    }

    public int getProductCount() {
        return driver.findElements(PRODUCT_CARDS).size();
    }

    public String getNoResultsMessage() {
        return getText(NO_RESULTS);
    }

    public String getFirstProductName() {
        return getProductNames().get(0);
    }

    public double getFirstProductPrice() {
        return getProductPrices().get(0);
    }

    public ProductPage openFirstProduct() {
        waitForAllVisible(PRODUCT_CARDS).get(0).click();
        ProductPage productPage = new ProductPage(driver);
        productPage.waitUntilLoaded();
        return productPage;
    }
}
