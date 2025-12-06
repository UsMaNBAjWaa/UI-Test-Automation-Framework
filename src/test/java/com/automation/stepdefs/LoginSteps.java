package com.automation.stepdefs;

import com.automation.hooks.TestHooks;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginSteps {
    
    private WebDriver driver;
    
    @When("I login with username {string} and password {string}")
    public void i_login_with_username_and_password(String username, String password) {
        TestHooks hooks = new TestHooks();
        driver = hooks.getDriver();
        
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();
    }
    
    @Then("I should be on products page")
    public void i_should_be_on_products_page() {
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
    }
    
    @Then("I should see login error")
    public void i_should_see_login_error() {
        String error = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        Assert.assertTrue(error.contains("Epic sadface"));
    }
}