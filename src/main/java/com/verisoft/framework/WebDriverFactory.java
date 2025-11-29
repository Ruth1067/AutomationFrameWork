package com.verisoft.framework;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;


public class WebDriverFactory {
    private static final ThreadLocal<WebDriver> THREAD_DRIVER = new ThreadLocal<>();

    public static WebDriver getDriver() {
        if (THREAD_DRIVER.get() == null) {
            String runMode = System.getProperty("runMode", "local"); // local | grid
            if ("grid".equalsIgnoreCase(runMode)) {
                THREAD_DRIVER.set(createRemoteDriver());
            } else {
                THREAD_DRIVER.set(createLocalDriver());
            }
            THREAD_DRIVER.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
            THREAD_DRIVER.get().manage().window().maximize();
        }
        return THREAD_DRIVER.get();
    }

    private static WebDriver createLocalDriver() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--disable-dev-shm-usage");
        return new ChromeDriver(options);
    }

    private static WebDriver createRemoteDriver() {
        try {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            return new RemoteWebDriver(new URL(System.getProperty("gridUrl", "http://localhost:4444/wd/hub")), options);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void quitDriver() {
        WebDriver driver = THREAD_DRIVER.get();
        if (driver != null) {
            driver.quit();
            THREAD_DRIVER.remove();
        }
    }
}
