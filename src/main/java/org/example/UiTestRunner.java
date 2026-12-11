package org.example;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/main/resources/features/",
        glue = {"steps"},
        tags = "@ui",
        plugin = {"pretty", "html:target/cucumber-ui-report.html", "json:target/cucumber-ui.json"}
)
public class UiTestRunner extends AbstractTestNGCucumberTests {
}