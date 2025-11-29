package com.verisoft.tests;

import com.verisoft.pages.ProfilePage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ProfilePageTest extends BaseTest {

    @Test
    @DisplayName("update profile test")
    public void updateProfileTest() {
        String url = "https://demoqa.com/profile";
        ProfilePage profile = new ProfilePage(driver)
                .open(url)
                .enterName("RuthGreiniman")
                .enterEmail("r@gmail.com")
                .save();

        // אין בדיקה ספציפית, פשוט פעולה גנרית
    }
}
