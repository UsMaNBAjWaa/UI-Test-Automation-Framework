package com.automation.hooks;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class TestFirefox {
    
    @Test
    public void testFirefoxWorks() {
        System.out.println("Testing Firefox setup...");
        
        WebDriver driver = null;
        try {
            // 1. Setup Firefox driver AUTOMATICALLY
            WebDriverManager.firefoxdriver().setup();
            
            // 2. Create Firefox driver
            driver = new FirefoxDriver();
            
            // 3. Test with SauceDemo
            driver.get("https://www.saucedemo.com");
            
            System.out.println("✅ SUCCESS! Firefox opened!");
            System.out.println("Title: " + driver.getTitle());
            System.out.println("URL: " + driver.getCurrentUrl());
            
            // Show for 5 seconds
            Thread.sleep(5000);
            
        } catch (Exception e) {
            System.err.println("❌ ERROR: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }
    }
}
