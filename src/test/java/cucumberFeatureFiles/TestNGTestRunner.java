package cucumberFeatureFiles;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/resources/features",
	    glue = "stepDefinitionFiles",
	    plugin = {"pretty", "html:target/cucumber-reports.html"},
	    monochrome = true
		)

public class TestNGTestRunner extends AbstractTestNGCucumberTests{

}
