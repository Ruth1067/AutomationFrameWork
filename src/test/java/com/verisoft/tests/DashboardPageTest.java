package com.verisoft.tests;

import com.verisoft.pages.DashboardPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class DashboardPageTest extends BaseTest {

    @Test
    @DisplayName("dashboard title test")
    public void dashboardTitleTest() {
        String url = "https://demoqa.com/dashboard";
        DashboardPage dashboard = new DashboardPage(driver).open(url);

        Assertions.assertNotNull(dashboard.getTitle(),"dashboard's title is null");
        dashboard.clickCreate(); // פעולה גנרית
    }
}
