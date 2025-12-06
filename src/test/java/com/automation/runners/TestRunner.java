package com.automation.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = {
        "com.automation.stepdefs",
        "com.automation.hooks",
        "com.automation.stepdefs.CommonSteps"  // ADD THIS
    },
    plugin = {
        "pretty",
        "html:target/cucumber-reports.html",
        "json:target/cucumber.json",
        "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
    },
    		tags = "@smoke or @login or @product or @checkout or @ui or @redis or @database or @excel",
    		  	
    monochrome = true
)

public class TestRunner extends AbstractTestNGCucumberTests {
}