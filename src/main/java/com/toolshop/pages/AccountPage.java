package com.toolshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountPage extends BasePage {
    public static final String URL = BASE_URL + "/#/account";

    private static final By PAGE_TITLE = By.cssSelector("[data-test='page-title']");
    private static final By NAV_USER_MENU = By.cssSelector("[data-test='nav-user-menu']");
    private static final By NAV_SIGN_OUT = By.cssSelector("[data-test='nav-sign-out']");

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    public void waitUntilLoaded() {
        waitForUrlContains("/#/account");
        waitForVisible(PAGE_TITLE);
    }

    public String getHeading() {
        return getText(PAGE_TITLE);
    }

    public String getNavbarUserName() {
        return getText(NAV_USER_MENU);
    }

    public LoginPage logout() {
        waitUntilLoaded();
        click(NAV_USER_MENU);
        click(NAV_SIGN_OUT);

        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitUntilOpened();
        return loginPage;
    }
}
