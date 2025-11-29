/// /package com.verisoft.tests;
/// /
/// /import com.verisoft.pages.LoginPage;
/// /import org.junit.jupiter.api.Assertions;
/// /import org.junit.jupiter.api.Test;
/// /
/// /public class LoginTest extends BaseTest {
/// /
/// /    @Test
/// /    public void successfulLogin() {
/// /        new LoginPage(driver)
/// /                .open("https://demoqa.com/login")
/// /                .enterUsername("RuthGreiniman")
/// /                .enterPassword("rut1067RUT*")
/// /                .submit();
/// /
/// /        Assertions.assertTrue(driver.getTitle().contains("DEMOQA"));
/// /    }
/// /}
//package com.verisoft.tests;
//
//import com.verisoft.pages.LoginPage;
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.Test;
//
//public class LoginTest extends BaseTest {
//
//    @Test
//    public void dynamicLocatorsTest() {
//
//        new LoginPage(driver)
//                .open("https://demoqa.com/login")
//                .enterUsername("RuthGreiniman")
//                .enterPassword("rut1067RUT*")
//                .submit();
//
//        Assertions.assertTrue(driver.getTitle().contains("DEMOQA"));
//    }
//}
package com.verisoft.tests;

import com.verisoft.framework.ConfigLoader;
import com.verisoft.framework.locators.LocatorFactory;
import com.verisoft.pages.LoginPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

/**
 * Example test using LoginPage with dynamic locators
 * Fully generic and reusable
 */
public class LoginTest extends BaseTest {

    @Test
    @DisplayName("login Test")
    public void loginTest() {
        String url = ConfigLoader.get("login.url");
//        String testUrl = "https://demoqa.com/login"; // URL can be any
        String username = "testUser";
        String password = "testPassword";

        new LoginPage(driver)
                .open(url)
                .enterUsername(username)
                .enterPassword(password)
                .submit();

        // Example assertion: page title contains "DEMO" (generic)
        Assertions.assertTrue(driver.getTitle().contains("DEMO"), "page title doesnwt contain 'DEMO'");
    }
}
