package com.pom.utils;

/**
 * Central place for the SauceDemo standard credentials.
 * Kept out of the page objects so tests read clearly.
 */
public class TestData {

    public static final String STANDARD_USER = "standard_user";
    public static final String LOCKED_OUT_USER = "locked_out_user";
    public static final String PASSWORD = "secret_sauce";

    private TestData() {}
}
