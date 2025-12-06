package com.automation.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.ByteArrayInputStream;

public class TestHooks {
    
    // ⭐⭐⭐ MUST HAVE "static" KEYWORD ⭐⭐⭐
    private static WebDriver driver;
    
    @Before
    public void setUp(Scenario scenario) {
        System.out.println("🚀 Starting test: " + scenario.getName());
        
        if (driver == null) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
            driver.manage().window().maximize();
            System.out.println("✅ Firefox browser started");
        }
    }
    
    // ⭐⭐⭐ MUST HAVE "static" KEYWORD ⭐⭐⭐
    public static WebDriver getDriver() {
        return driver;
    }
    
    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            try {
                byte[] screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BYTES);
                
                Allure.addAttachment(
                    "FAILED: " + scenario.getName(),
                    "image/png",
                    new ByteArrayInputStream(screenshot),
                    "png"
                );
                System.out.println("📸 Screenshot saved");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        
        // Close browser after each test
        if (driver != null) {
            driver.quit();
            driver = null; // Reset for next test
            System.out.println("🔴 Browser closed");
        }
    }
}