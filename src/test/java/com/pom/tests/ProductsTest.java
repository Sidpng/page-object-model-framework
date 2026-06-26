package com.pom.tests;

import com.pom.base.BaseTest;
import com.pom.pages.LoginPage;
import com.pom.pages.ProductsPage;
import com.pom.utils.TestData;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class ProductsTest extends BaseTest {

    private ProductsPage products;

    @BeforeMethod(dependsOnMethods = "setUp")
    public void login() {
        products = new LoginPage(driver)
                .open()
                .loginAs(TestData.STANDARD_USER, TestData.PASSWORD);
    }

    @Test(description = "Inventory shows the expected six products")
    public void inventory_showsSixProducts() {
        assertEquals(products.getProductCount(), 6,
                "SauceDemo should list 6 products");
    }

    @Test(description = "Adding a product updates the cart badge")
    public void addToCart_updatesCartBadge() {
        products.addBackpackToCart();
        assertEquals(products.getCartCount(), "1",
                "Cart badge should read 1 after adding one item");
    }

    @Test(description = "Logout returns the user to the login screen")
    public void logout_returnsToLogin() {
        LoginPage login = products.logout();
        // login button reappears => we are back on the login page
        login.attemptLogin("", "");
        assertTrue(login.isErrorDisplayed(),
                "After logout we should be back on the login page");
    }
}
