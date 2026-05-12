package tests;

import base.BaseTest;

import listeners.TestListener;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import pages.LoginPage;

@Listeners(TestListener.class)

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {

        // Create LoginPage Object
        LoginPage loginPage =
                new LoginPage(driver);

        // Login with REAL Existing Account
        loginPage.login(
                "dharshinin420@gmail.com",
                "Kharna@420"
        );

        // Verify Login Success
        Assert.assertTrue(
                loginPage.isLoginSuccessful(),
                "Login Failed!"
        );

        System.out.println(
                "Login Test Passed Successfully"
        );
    }
}