package com.verisoft.pages;

import com.verisoft.framework.locators.LocatorFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for Profile Page
 * Fully generic, supports dynamic locators
 */
public class ProfilePage {

    private final WebDriver driver;

    private final By nameField = LocatorFactory.get("profile.nameField");
    private final By emailField = LocatorFactory.get("profile.emailField");
    private final By saveButton = LocatorFactory.get("profile.saveButton");

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
    }

    public ProfilePage open(String url) {
        driver.get(url);
        return this;
    }

    public ProfilePage enterName(String name) {
        driver.findElement(nameField).clear();
        driver.findElement(nameField).sendKeys(name);
        return this;
    }

    public ProfilePage enterEmail(String email) {
        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);
        return this;
    }

    public ProfilePage save() {
        driver.findElement(saveButton).click();
        return this;
    }
}
