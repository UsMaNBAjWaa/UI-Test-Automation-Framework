package com.automation.stepdefs;

import com.automation.hooks.TestHooks;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class UIValidationSteps {
    
    @Then("verify page title contains {string}")
    public void verify_page_title_contains(String expectedText) {
        WebDriver driver = TestHooks.getDriver();
        String actualTitle = driver.getTitle();
        Assert.assertTrue(actualTitle.contains(expectedText),
            "Page title should contain: " + expectedText);
        System.out.println("✅ Page title verified: " + actualTitle);
    }
}