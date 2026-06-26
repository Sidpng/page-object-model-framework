package com.pom.tests;

import com.pom.base.BaseTest;
import com.pom.pages.LoginPage;
import com.pom.pages.ProductsPage;
import com.pom.utils.TestData;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class LoginTest extends BaseTest {

    @Test(description = "Valid login lands on the products page")
    public void validLogin_landsOnProductsPage() {
        ProductsPage products = new LoginPage(driver)
                .open()
                .loginAs(TestData.STANDARD_USER, TestData.PASSWORD);

        assertTrue(products.isLoaded(), "Products page should load after login");
        assertEquals(products.getTitle(), "Products");
    }

    @Test(description = "Locked-out user sees an error and cannot log in")
    public void lockedOutUser_seesError() {
        LoginPage login = new LoginPage(driver).open();
        login.attemptLogin(TestData.LOCKED_OUT_USER, TestData.PASSWORD);

        assertTrue(login.isErrorDisplayed(), "Error message should be shown");
        assertTrue(login.getErrorMessage().contains("locked out"),
                "Error should mention the user is locked out");
    }

    @DataProvider(name = "invalidCredentials")
    public Object[][] invalidCredentials() {
        return new Object[][]{
                {"standard_user", "wrong_password"},
                {"no_such_user", "secret_sauce"},
                {"", ""}
        };
    }

    @Test(dataProvider = "invalidCredentials",
          description = "Invalid credentials are rejected with an error")
    public void invalidLogin_isRejected(String user, String pass) {
        LoginPage login = new LoginPage(driver).open();
        login.attemptLogin(user, pass);

        assertTrue(login.isErrorDisplayed(),
                "Error expected for credentials: '" + user + "' / '" + pass + "'");
    }
}
