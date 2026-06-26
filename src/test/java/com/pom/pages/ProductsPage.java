package com.pom.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page object for the products/inventory page shown after a successful login.
 */
public class ProductsPage extends BasePage {

    private final By pageTitle = By.cssSelector(".title");
    private final By inventoryItems = By.cssSelector(".inventory_item");
    private final By cartBadge = By.cssSelector(".shopping_cart_badge");
    private final By menuButton = By.id("react-burger-menu-btn");
    private final By logoutLink = By.id("logout_sidebar_link");

    // "Add to cart" button for the backpack — stable data-test hook
    private final By addBackpackButton =
            By.cssSelector("[data-test='add-to-cart-sauce-labs-backpack']");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return isDisplayed(pageTitle);
    }

    public String getTitle() {
        return getText(pageTitle);
    }

    public int getProductCount() {
        return driver.findElements(inventoryItems).size();
    }

    public ProductsPage addBackpackToCart() {
        click(addBackpackButton);
        return this;
    }

    public String getCartCount() {
        return isDisplayed(cartBadge) ? getText(cartBadge) : "0";
    }

    public LoginPage logout() {
        click(menuButton);
        // The side menu slides in via CSS animation; wait for the link to be
        // visible, then JS-click to avoid the mid-animation "clickable but
        // not interactable" race in headless Chrome.
        waitForVisible(logoutLink);
        jsClick(logoutLink);
        return new LoginPage(driver);
    }
}
