//package com.verisoft.framework.locators;
//
//import com.verisoft.framework.config.LocatorsConfig;
//import org.openqa.selenium.By;
//
//public class LocatorFactory {
//
//    public static By get(String key) {
//        String raw = LocatorsConfig.getRaw(key);
//
//        if (raw.startsWith("id="))
//            return By.id(raw.substring(3));
//
//        if (raw.startsWith("css="))
//            return By.cssSelector(raw.substring(4));
//
//        if (raw.startsWith("xpath="))
//            return By.xpath(raw.substring(6));
//
//        if (raw.startsWith("name="))
//            return By.name(raw.substring(5));
//
//        throw new RuntimeException("Unknown locator strategy in: " + raw);
//    }
//}
package com.verisoft.framework.locators;

import org.openqa.selenium.By;
import java.util.Properties;
import java.io.InputStream;

/**
 * Factory for dynamic locators.
 * Loads locators from external file (JSON, YAML, or Properties)
 */
public class LocatorFactory {

    private static final Properties locators = new Properties();

    static {
        try (InputStream input = LocatorFactory.class.getClassLoader().getResourceAsStream("locators.properties")) {
            locators.load(input);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load locators", e);
        }
    }

    public static By get(String key) {
        String locator = locators.getProperty(key);
        if (locator == null) {
            throw new RuntimeException("Locator not found for key: " + key);
        }

        // Example: "id=username" or "xpath=//input[@name='password']"
        String[] parts = locator.split("=", 2);
        switch (parts[0].toLowerCase()) {
            case "id":
                return By.id(parts[1]);
            case "name":
                return By.name(parts[1]);
            case "xpath":
                return By.xpath(parts[1]);
            case "css":
                return By.cssSelector(parts[1]);
            case "classname":
                return By.className(parts[1]);
            default:
                throw new RuntimeException("Unsupported locator type: " + parts[0]);
        }
    }
}
