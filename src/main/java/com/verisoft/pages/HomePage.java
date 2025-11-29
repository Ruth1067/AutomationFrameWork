package com.verisoft.pages;

import com.verisoft.framework.locators.LocatorFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for Home Page
 * Fully generic, locators loaded dynamically
 */
public class HomePage {

    private final WebDriver driver;

    private final By welcomeMessage = LocatorFactory.get("home.welcomeMessage");
    private final By logoutButton = LocatorFactory.get("home.logoutButton");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public HomePage open(String url) {
        driver.get(url);
        return this;
    }

    public String getWelcomeMessage() {
        return driver.findElement(welcomeMessage).getText();
    }

    public HomePage logout() {
        driver.findElement(logoutButton).click();
        return this;
    }
}
