package com.verisoft.extensions;

import com.verisoft.framework.WebDriverFactory;
import org.junit.jupiter.api.extension.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotOnFailureExtension implements TestWatcher {

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        try {
            WebDriver driver = WebDriverFactory.getDriver();
            if (driver instanceof TakesScreenshot) {
                byte[] bytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                String name = context.getDisplayName() + "_" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
                Path out = Path.of("target/screenshots", name + ".png");
                Files.createDirectories(out.getParent());
                Files.write(out, bytes);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
