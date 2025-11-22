package com.test;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "./src/main/resources/OrangeHrm.feature", // Path to your feature files
    glue = "com.BddLogin",                 // Package where your step definitions are located
    tags = "@Smoke",               // Optional: Run scenarios with specific tags
    plugin = {"json:target/cucumber.json"},
    monochrome = true
)
public class Runner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true) // Optional: For parallel execution of scenarios
    public Object[][] scenarios() {
        return super.scenarios();
    }
}





