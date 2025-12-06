package com.automation.stepdefs;

import com.automation.hooks.TestHooks;
import io.cucumber.java.en.Given;
import org.openqa.selenium.WebDriver;

public class CommonSteps {
    
    @Given("I am on the homepage")
    public void i_am_on_the_homepage() {
        // ⭐⭐⭐ MUST call getDriver() and assign to local variable ⭐⭐⭐
        WebDriver driver = TestHooks.getDriver();
        driver.get("https://www.saucedemo.com");
    }
    
    @Given("I am logged in successfully")
    public void i_am_logged_in_successfully() {
        // ⭐⭐⭐ MUST call getDriver() and assign to local variable ⭐⭐⭐
        WebDriver driver = TestHooks.getDriver();
        driver.get("https://www.saucedemo.com");
        
        driver.findElement(org.openqa.selenium.By.id("user-name"))
              .sendKeys("standard_user");
        driver.findElement(org.openqa.selenium.By.id("password"))
              .sendKeys("secret_sauce");
        driver.findElement(org.openqa.selenium.By.id("login-button"))
              .click();
    }
}