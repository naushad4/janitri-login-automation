package com.janitri.tests;

import com.janitri.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(priority = 1, description = "Validate presence of page elements (title, input fields, eye icon)")
    public void testPageElementsPresence() {
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertEquals(loginPage.getPageTitle(), "Janitri", "Page title is incorrect.");
        Assert.assertTrue(loginPage.isUserIdInputDisplayed(), "User ID input is not displayed.");
        Assert.assertTrue(loginPage.isPasswordInputDisplayed(), "Password input is not displayed.");
        Assert.assertTrue(loginPage.isPasswordToggleDisplayed(), "Password visibility toggle is not displayed.");
    }

    @Test(priority = 2, description = "Attempt login with blank fields and verify UI behavior")
    public void testLoginButtonDisabledWhenFieldsAreEmpty() {
        LoginPage loginPage = new LoginPage(driver);
        // Per the assignment, this validates the login button is disabled when fields are empty.
        Assert.assertFalse(loginPage.isLoginButtonEnabled(), "Login button should be disabled when fields are empty.");
    }

    @Test(priority = 3, description = "Enter random credentials and capture error message")
    public void testInvalidLoginShowErrorMsg() {
        LoginPage loginPage = new LoginPage(driver);
        // Per the assignment, this test enters random credentials and captures the error message.
        loginPage.login("randomUser", "randomPassword");
        
        String errorMessage = loginPage.getErrorMessage();
        System.out.println("Captured Error Message: " + errorMessage); // Print the error message
        Assert.assertTrue(errorMessage.contains("Invalid"), "Error message for invalid login is not as expected.");
    }

    @Test(priority = 4, description = "Validate password masking/unmasking toggle")
    public void testPasswordMaskingToggleButton() {
        LoginPage loginPage = new LoginPage(driver);
        // Per the assignment, this validates the password masking toggle.
        loginPage.enterPassword("mysecret");

        // 1. Verify password is masked by default
        Assert.assertEquals(loginPage.getPasswordInputType(), "password", "Password is not masked by default.");

        // 2. Click toggle and verify password is unmasked
        loginPage.clickPasswordVisibilityToggle();
        Assert.assertEquals(loginPage.getPasswordInputType(), "text", "Password is not unmasked after clicking the toggle.");

        // 3. Click toggle again and verify password is masked
        loginPage.clickPasswordVisibilityToggle();
        Assert.assertEquals(loginPage.getPasswordInputType(), "password", "Password is not masked again after the second click.");
    }
}