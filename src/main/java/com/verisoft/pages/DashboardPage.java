package com.verisoft.pages;

import com.verisoft.framework.locators.LocatorFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for Dashboard Page
 * Fully generic and reusable
 */
public class DashboardPage {

    private final WebDriver driver;

    private final By dashboardTitle = LocatorFactory.get("dashboard.title");
    private final By createButton = LocatorFactory.get("dashboard.createButton");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    public DashboardPage open(String url) {
        driver.get(url);
        return this;
    }

    public String getTitle() {
        return driver.findElement(dashboardTitle).getText();
    }

    public DashboardPage clickCreate() {
        driver.findElement(createButton).click();
        return this;
    }
}
