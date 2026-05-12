package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.RegisterPage;

public class RegisterTest extends BaseTest {

    @Test
    public void userRegistrationTest() {

        RegisterPage registerPage =
                new RegisterPage(driver);

        // Unique Email
        String email =
                "user" + System.currentTimeMillis()
                        + "@gmail.com";

        // Register User
        registerPage.registerUser(
                "Kharna",
                email
        );

        // Verification
        Assert.assertTrue(
                registerPage.isRegistrationPageDisplayed(),
                "Registration Failed!"
        );

        System.out.println(
                "Registration Test Passed Successfully"
        );
    }
}