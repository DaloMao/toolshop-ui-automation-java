package com.toolshop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

class AuthTest {
    private WebDriver driver;
    private Wait<WebDriver> wait;

    @BeforeEach
    void setup() {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", Map.of(
                "credentials_enable_service", false,
                "profile.password_manager_enabled", false,
                "profile.password_manager_leak_detection", false
        ));
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://with-bugs.practicesoftwaretesting.com/#/auth/login");
        wait = new WebDriverWait(driver, Duration.ofSeconds(3));
    }

    @AfterEach
    void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @DisplayName("TC-AUTH-01: Successful login with valid credentials")
    @Test
    void shouldLoginWithValidCredentials() {

        String email = "customer2@practicesoftwaretesting.com";
        String password = "welcome01";
        String expectedUrl = "https://with-bugs.practicesoftwaretesting.com/#/account";
        String expectedHeading = "My account";
        String expectedName = "Jack Howe";

        WebElement emailBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='email']")));
        WebElement passwordBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='password']")));
        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[data-test='login-submit']")));

        emailBox.sendKeys(email);
        passwordBox.sendKeys(password);
        submitButton.click();

        WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='page-title']")));
        WebElement name = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='nav-user-menu']")));

        assertEquals(expectedUrl, driver.getCurrentUrl());
        assertEquals(expectedHeading, heading.getText().trim());
        assertEquals(expectedName, name.getText().trim());
    }

    @DisplayName("TC-AUTH-02: Login fails with invalid password")
    @Test
    void shouldFailLoginWithInvalidPassword() {

        String email = "customer2@practicesoftwaretesting.com";
        String password = "wrongPassword123";
        String expectedUrl = "https://with-bugs.practicesoftwaretesting.com/#/auth/login";
        String expectedError = "Invalid email or password";

        WebElement emailBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='email']")));
        WebElement passwordBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='password']")));
        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[data-test='login-submit']")));

        emailBox.sendKeys(email);
        passwordBox.sendKeys(password);
        submitButton.click();

        WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='login-error']")));

        assertEquals(expectedUrl, driver.getCurrentUrl());
        assertEquals(expectedError, errorMessage.getText().trim());
    }

    @DisplayName("TC-AUTH-03: Login fails with non-existent email")
    @Test
    void shouldFailLoginWithNonExistentEmail() {

        String email = "nonexistent@example.com";
        String password = "welcome01";
        String expectedUrl = "https://with-bugs.practicesoftwaretesting.com/#/auth/login";
        String expectedError = "Invalid email or password";

        WebElement emailBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='email']")));
        WebElement passwordBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='password']")));
        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[data-test='login-submit']")));

        emailBox.sendKeys(email);
        passwordBox.sendKeys(password);
        submitButton.click();

        WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='login-error']")));

        assertEquals(expectedUrl, driver.getCurrentUrl());
        assertEquals(expectedError, errorMessage.getText().trim());
    }

    @DisplayName("TC-AUTH-04: Login fails with empty fields")
    @Test
    void shouldFailLoginWithEmptyFields() {

        String expectedUrl = "https://with-bugs.practicesoftwaretesting.com/#/auth/login";
        String expectedEmailError = "E-mail is required.";
        String expectedPasswordError = "Password is required.";

        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[data-test='login-submit']")));

        submitButton.click();

        WebElement emailError = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='email-error']")));
        WebElement passwordError = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='password-error']")));

        assertEquals(expectedUrl, driver.getCurrentUrl());
        assertEquals(expectedEmailError, emailError.getText().trim());
        assertEquals(expectedPasswordError, passwordError.getText().trim());
    }

    @DisplayName("TC-AUTH-05: Login fails with invalid email format")
    @Test
    void shouldFailLoginWithInvalidEmailFormat() {

        String email = "invalid-email-format";
        String password = "welcome01";
        String expectedUrl = "https://with-bugs.practicesoftwaretesting.com/#/auth/login";
        String expectedEmailError = "E-mail format is invalid.";

        WebElement emailBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='email']")));
        WebElement passwordBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='password']")));
        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[data-test='login-submit']")));

        emailBox.sendKeys(email);
        passwordBox.sendKeys(password);
        submitButton.click();

        WebElement emailError = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='email-error']")));

        assertEquals(expectedUrl, driver.getCurrentUrl());
        assertEquals(expectedEmailError, emailError.getText().trim());
    }

    @DisplayName("TC-AUTH-06: Successful logout")
    @Test
    void shouldLogoutSuccessfully() {

        String email = "customer2@practicesoftwaretesting.com";
        String password = "welcome01";
        String expectedUrl = "https://with-bugs.practicesoftwaretesting.com/#/auth/login";

        WebElement emailBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='email']")));
        WebElement passwordBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='password']")));
        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[data-test='login-submit']")));

        emailBox.sendKeys(email);
        passwordBox.sendKeys(password);
        submitButton.click();

        wait.until(ExpectedConditions.urlContains("/#/account"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='page-title']")));

        WebElement userMenu = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[data-test='nav-user-menu']")));
        userMenu.click();

        WebElement signOutButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[data-test='nav-sign-out']")));
        signOutButton.click();

        WebElement signInLink = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='nav-sign-in']")));

        wait.until(ExpectedConditions.urlToBe(expectedUrl));

        assertEquals(expectedUrl, driver.getCurrentUrl());
        assertTrue(signInLink.isDisplayed());
    }
}
