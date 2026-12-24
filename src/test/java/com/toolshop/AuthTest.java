package com.toolshop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.toolshop.pages.AccountPage;
import com.toolshop.pages.LoginPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class AuthTest extends BaseTest {
    private static final String VALID_EMAIL = "customer2@practicesoftwaretesting.com";
    private static final String VALID_PASSWORD = "welcome01";

    private LoginPage loginPage;

    @BeforeEach
    void openLoginPage() {
        loginPage = new LoginPage(driver).open();
    }

    @DisplayName("TC-AUTH-01: Successful login with valid credentials")
    @Test
    void shouldLoginWithValidCredentials() {
        loginPage.login(VALID_EMAIL, VALID_PASSWORD);

        AccountPage accountPage = new AccountPage(driver);
        accountPage.waitUntilLoaded();

        assertEquals(AccountPage.URL, accountPage.getCurrentUrl());
        assertEquals("My account", accountPage.getHeading());
        assertEquals("Jack Howe", accountPage.getNavbarUserName());
    }

    @DisplayName("TC-AUTH-02: Login fails with invalid password")
    @Test
    void shouldFailLoginWithInvalidPassword() {
        loginPage.login(VALID_EMAIL, "wrongPassword123");

        assertEquals(LoginPage.URL, loginPage.getCurrentUrl());
        assertEquals("Invalid email or password", loginPage.getLoginError());
    }

    @DisplayName("TC-AUTH-03: Login fails with non-existent email")
    @Test
    void shouldFailLoginWithNonExistentEmail() {
        loginPage.login("nonexistent@example.com", VALID_PASSWORD);

        assertEquals(LoginPage.URL, loginPage.getCurrentUrl());
        assertEquals("Invalid email or password", loginPage.getLoginError());
    }

    @DisplayName("TC-AUTH-04: Login fails with empty fields")
    @Test
    void shouldFailLoginWithEmptyFields() {
        loginPage.clickLogin();

        assertEquals(LoginPage.URL, loginPage.getCurrentUrl());
        assertEquals("E-mail is required.", loginPage.getEmailError());
        assertEquals("Password is required.", loginPage.getPasswordError());
    }

    @DisplayName("TC-AUTH-05: Login fails with invalid email format")
    @Test
    void shouldFailLoginWithInvalidEmailFormat() {
        loginPage.login("invalid-email-format", VALID_PASSWORD);

        assertEquals(LoginPage.URL, loginPage.getCurrentUrl());
        assertEquals("E-mail format is invalid.", loginPage.getEmailError());
    }

    @DisplayName("TC-AUTH-06: Successful logout")
    @Test
    void shouldLogoutSuccessfully() {
        loginPage.login(VALID_EMAIL, VALID_PASSWORD);

        AccountPage accountPage = new AccountPage(driver);
        LoginPage afterLogoutPage = accountPage.logout();

        assertEquals(LoginPage.URL, afterLogoutPage.getCurrentUrl());
        assertTrue(afterLogoutPage.isSignInLinkVisible());
    }
}
