# Page Object Model Framework

[![UI Tests (POM)](https://github.com/Sidpng/page-object-model-framework/actions/workflows/ci.yml/badge.svg)](https://github.com/Sidpng/page-object-model-framework/actions/workflows/ci.yml)

A clean **Selenium 4 + TestNG** UI automation framework built the way real companies structure their automation — Page Object Model, not the copy-paste-everything YouTube way.

Tests run against [SauceDemo](https://www.saucedemo.com), the industry-standard demo target, headless in CI.

## Why POM matters

Locators and page actions live **inside page objects**. Tests read like plain English and never touch a raw CSS selector. When the UI changes, you fix one page object — not 50 tests.

```java
ProductsPage products = new LoginPage(driver)
        .open()
        .loginAs(STANDARD_USER, PASSWORD);

assertEquals(products.getTitle(), "Products");
```

## Architecture

```
src/test/java/com/pom/
├── base/
│   ├── DriverFactory.java   # builds Chrome (headless toggle via -Dheadless)
│   └── BaseTest.java        # driver lifecycle: setUp / tearDown per test
├── pages/
│   ├── BasePage.java        # shared explicit-wait + element helpers
│   ├── LoginPage.java       # login locators + actions
│   └── ProductsPage.java    # inventory locators + actions
├── tests/
│   ├── LoginTest.java       # valid, locked-out, data-driven invalid logins
│   └── ProductsTest.java    # product count, add-to-cart, logout
└── utils/
    └── TestData.java        # credentials
```

## What's covered

- **Valid login** → lands on products page
- **Locked-out user** → correct error surfaced
- **Invalid credentials** → data-driven across 3 bad inputs (`@DataProvider`)
- **Inventory** → asserts 6 products
- **Add to cart** → cart badge updates
- **Logout** → returns to login screen

## Run locally

```bash
# Prerequisites: Java 11+, Maven, Chrome installed
mvn test                      # headless (default)
mvn test -Dheadless=false     # watch the browser
```

Selenium 4 resolves the ChromeDriver binary automatically via **Selenium Manager** — no manual driver downloads.
