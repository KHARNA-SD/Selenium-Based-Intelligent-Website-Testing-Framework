package tests;

import base.BaseTest;

import listeners.TestListener;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import pages.CartPage;

@Listeners(TestListener.class)

public class CartTest extends BaseTest {

    @Test
    public void addProductToCartTest() {

        // Create CartPage Object
        CartPage cartPage =
                new CartPage(driver);

        // Open Products Page
        cartPage.openProductsPage();

        // Add Product
        cartPage.addFirstProductToCart();

        // Open Cart
        cartPage.clickViewCart();

        // Verification
        Assert.assertTrue(
                cartPage.isProductAddedToCart(),
                "Product Not Added To Cart!"
        );

        System.out.println(
                "Cart Test Passed Successfully"
        );
    }
}