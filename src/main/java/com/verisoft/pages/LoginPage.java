////package com.verisoft.pages;
////
////import org.openqa.selenium.By;
////import org.openqa.selenium.WebDriver;
////
////public class LoginPage {
////    private final WebDriver driver;
////    private final By username = By.id("userName");
////    private final By password = By.id("password");
////    private final By loginBtn = By.id("login");
////
////    public LoginPage(WebDriver driver) { this.driver = driver; }
////
////    public LoginPage open(String url) {
////        driver.get(url);
////        return this;
////    }
////
////    public LoginPage enterUsername(String u) {
////        driver.findElement(username).sendKeys(u);
////        return this;
////    }
////
////    public LoginPage enterPassword(String p) {
////        driver.findElement(password).sendKeys(p);
////        return this;
////    }
////
////    public void submit() {
////        driver.findElement(loginBtn).click();
////    }
////}
//package com.verisoft.pages;
//
//import com.verisoft.framework.locators.LocatorFactory;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//
//public class LoginPage {
//
//    private final WebDriver driver;
//
//    // Locators are dynamic from JSON
//    private final By username = LocatorFactory.get("login.username");
//    private final By password = LocatorFactory.get("login.password");
//    private final By loginBtn = LocatorFactory.get("login.button");
//
//    public LoginPage(WebDriver driver) {
//        this.driver = driver;
//    }
//
//    public LoginPage open(String url) {
//        driver.get(url);
//        return this;
//    }
//
//    public LoginPage enterUsername(String value) {
//        driver.findElement(username).sendKeys(value);
//        return this;
//    }
//
//    public LoginPage enterPassword(String value) {
//        driver.findElement(password).sendKeys(value);
//        return this;
//    }
//
//    public void submit() {
//        driver.findElement(loginBtn).click();
//    }
//}
package com.verisoft.pages;

import com.verisoft.framework.locators.LocatorFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for Login Page.
 * Supports dynamic locators from external source (JSON/Properties)
 * Fully generic and reusable.
 */
public class LoginPage {

    private final WebDriver driver;

    // Locators loaded dynamically from LocatorFactory
    private final By usernameField = LocatorFactory.get("login.username");
    private final By passwordField = LocatorFactory.get("login.password");
    private final By loginButton = LocatorFactory.get("login.button");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Opens a page by given URL
     * @param url the page URL
     * @return this instance for chaining
     */
    public LoginPage open(String url) {
        driver.get(url);
        return this;
    }

    /**
     * Enter username in the login form
     * @param username value to enter
     * @return this instance for chaining
     */
    public LoginPage enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
        return this;
    }

    /**
     * Enter password in the login form
     * @param password value to enter
     * @return this instance for chaining
     */
    public LoginPage enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
        return this;
    }

    /**
     * Submit the login form
     */
    public void submit() {
        driver.findElement(loginButton).click();
    }
}
