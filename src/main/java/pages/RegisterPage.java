package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {

    WebDriver driver;

    // Constructor
    public RegisterPage(WebDriver driver) {

        this.driver = driver;
    }

    // Locators
    By signupLoginBtn =
            By.xpath("//a[contains(text(),'Signup / Login')]");

    By nameField =
            By.xpath("//input[@data-qa='signup-name']");

    By emailField =
            By.xpath("//input[@data-qa='signup-email']");

    By signupBtn =
            By.xpath("//button[@data-qa='signup-button']");

    By accountInfoText =
            By.xpath("//b[contains(text(),'Enter Account Information')]");

    // Actions
    public void clickSignupLogin() {

        driver.findElement(signupLoginBtn).click();
    }

    public void enterName(String name) {

        driver.findElement(nameField).sendKeys(name);
    }

    public void enterEmail(String email) {

        driver.findElement(emailField).sendKeys(email);
    }

    public void clickSignupButton() {

        driver.findElement(signupBtn).click();
    }

    // Complete Registration Start
    public void registerUser(String name, String email) {

        clickSignupLogin();

        enterName(name);

        enterEmail(email);

        clickSignupButton();
    }

    // Verification
    public boolean isRegistrationPageDisplayed() {

        return driver.findElement(accountInfoText).isDisplayed();
    }
}