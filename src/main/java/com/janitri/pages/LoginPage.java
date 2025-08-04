package com.janitri.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    private WebDriver driver;

    // Locators using @FindBy
    @FindBy(id = "userID")
    private WebElement userIdInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "loginBtn")
    private WebElement loginButton;

    @FindBy(xpath = "//button[contains(@class, 'MuiButton-textSecondary')]")
    private WebElement passwordVisibilityToggle;

    @FindBy(xpath = "//div[contains(@class, 'MuiAlert-message')]")
    private WebElement errorMessageContainer;


    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Page Methods
    public String getPageTitle() {
        return driver.getTitle();
    }

    public boolean isUserIdInputDisplayed() {
        return userIdInput.isDisplayed();
    }

    public boolean isPasswordInputDisplayed() {
        return passwordInput.isDisplayed();
    }

    public boolean isPasswordToggleDisplayed() {
        return passwordVisibilityToggle.isDisplayed();
    }
    
    public void enterUserId(String userId) {
        userIdInput.sendKeys(userId);
    }

    public void enterPassword(String password) {
        passwordInput.sendKeys(password);
    }

    public void clickLoginButton() {
        loginButton.click();
    }

    // Method for: testLoginButtonDisabledWhenFieldAreEmpty()
    public boolean isLoginButtonEnabled() {
        return loginButton.isEnabled();
    }

    // Methods for: testPasswordMaskedbutton()
    public String getPasswordInputType() {
        return passwordInput.getAttribute("type");
    }

    public void clickPasswordVisibilityToggle() {
        passwordVisibilityToggle.click();
    }

    // Methods for: testInvalidLoginShowErrorMsg()
    public void login(String userId, String password) {
        enterUserId(userId);
        enterPassword(password);
        clickLoginButton();
    }

    public String getErrorMessage() {
        return errorMessageContainer.getText();
    }
}