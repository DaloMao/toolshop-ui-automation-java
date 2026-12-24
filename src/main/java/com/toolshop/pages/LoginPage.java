package com.toolshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    public static final String URL = BASE_URL + "/#/auth/login";

    private static final By EMAIL_INPUT = By.cssSelector("[data-test='email']");
    private static final By PASSWORD_INPUT = By.cssSelector("[data-test='password']");
    private static final By LOGIN_BUTTON = By.cssSelector("[data-test='login-submit']");
    private static final By LOGIN_ERROR = By.cssSelector("[data-test='login-error']");
    private static final By EMAIL_ERROR = By.cssSelector("[data-test='email-error']");
    private static final By PASSWORD_ERROR = By.cssSelector("[data-test='password-error']");
    private static final By NAV_SIGN_IN = By.cssSelector("[data-test='nav-sign-in']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        driver.get(URL);
        return this;
    }

    public void login(String email, String password) {
        type(EMAIL_INPUT, email);
        type(PASSWORD_INPUT, password);
        click(LOGIN_BUTTON);
    }

    public void clickLogin() {
        click(LOGIN_BUTTON);
    }

    public String getLoginError() {
        return getText(LOGIN_ERROR);
    }

    public String getEmailError() {
        return getText(EMAIL_ERROR);
    }

    public String getPasswordError() {
        return getText(PASSWORD_ERROR);
    }

    public boolean isSignInLinkVisible() {
        return isVisible(NAV_SIGN_IN);
    }

    public void waitUntilOpened() {
        waitForUrlToBe(URL);
    }
}
