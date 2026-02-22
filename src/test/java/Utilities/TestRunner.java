package Utilities;

import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

@CucumberOptions(features = "src/test/java/CucumberFeatureFiles/JenkinsIntegration.feature", 
	glue = "StepDefinitions", 
	monochrome = true, 
	dryRun = false, 
	plugin = {"pretty", "html:target/cucumber-report-html" }

)

public class TestRunner extends AbstractTestNGCucumberTests{

}
