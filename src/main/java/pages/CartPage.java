package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage extends BasePage {

    WebDriver driver;

    WebDriverWait wait;

    // Constructor
    public CartPage(WebDriver driver) {

        super(driver);

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );
    }

    // Locators
    By productsBtn =
            By.xpath("//a[@href='/products']");

    By addToCartBtn =
            By.xpath("(//a[contains(text(),'Add to cart')])[1]");

    By viewCartBtn =
            By.xpath("//u[contains(text(),'View Cart')]");

    By cartProduct =
            By.xpath("//td[@class='cart_description']");

    // Open Products Page
    public void openProductsPage() {

        driver.findElement(productsBtn).click();
    }

    // Add Product Using JavaScript Click
    public void addFirstProductToCart() {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        addToCartBtn
                )
        );

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].click();",
                driver.findElement(addToCartBtn)
        );
    }

    // Open Cart
    public void clickViewCart() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        viewCartBtn
                )
        );

        driver.findElement(viewCartBtn)
                .click();
    }

    // Verification
    public boolean isProductAddedToCart() {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        cartProduct
                )
        );

        return driver.findElement(
                cartProduct
        ).isDisplayed();
    }
}