package com.verisoft.tests;

import com.verisoft.framework.WebDriverFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

public abstract class BaseTest {
    protected WebDriver driver;

    @BeforeEach
    public void setup() {
        driver = WebDriverFactory.getDriver();
    }

    @AfterEach
    public void teardown() {
        WebDriverFactory.quitDriver();
    }
}
