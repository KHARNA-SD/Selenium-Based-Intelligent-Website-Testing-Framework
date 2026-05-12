package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends BasePage {

    WebDriver driver;

    WebDriverWait wait;

    // Constructor
    public LoginPage(WebDriver driver) {

        super(driver);

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );
    }

    // Locators
    By signupLoginBtn =
            By.xpath("//a[contains(text(),'Signup / Login')]");

    By loginEmailField =
            By.xpath("//input[@data-qa='login-email']");

    By loginPasswordField =
            By.xpath("//input[@data-qa='login-password']");

    By loginBtn =
            By.xpath("//button[@data-qa='login-button']");

    By loggedInText =
            By.xpath("//a[contains(text(),'Logged in as')]");

    // Actions
    public void clickSignupLogin() {

        driver.findElement(signupLoginBtn).click();
    }

    public void enterEmail(String email) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        loginEmailField
                )
        );

        driver.findElement(loginEmailField)
                .sendKeys(email);
    }

    public void enterPassword(String password) {

        driver.findElement(loginPasswordField)
                .sendKeys(password);
    }

    public void clickLoginButton() {

        driver.findElement(loginBtn).click();
    }

    // Complete Login Method
    public void login(
            String email,
            String password) {

        clickSignupLogin();

        enterEmail(email);

        enterPassword(password);

        clickLoginButton();
    }

    // Verification
    public boolean isLoginSuccessful() {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        loggedInText
                )
        );

        return driver.findElement(
                loggedInText
        ).isDisplayed();
    }
}