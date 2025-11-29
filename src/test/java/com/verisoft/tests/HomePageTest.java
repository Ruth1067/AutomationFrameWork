package com.verisoft.tests;

import com.verisoft.pages.HomePage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class HomePageTest extends BaseTest {

    @Test
    @DisplayName("home page welcome test")
    public void homePageWelcomeTest() {
        String url = "https://demoqa.com/home";
        HomePage homePage = new HomePage(driver).open(url);

        String message = homePage.getWelcomeMessage();
        Assertions.assertNotNull(message,"welcome message is null");
        Assertions.assertFalse(message.isEmpty(),"welcome message is empty");
    }
}
