package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/resources/opencart.feature",
		glue = {"steps","hooks"},
		plugin = {"pretty", "html:target/Report.html"},
		monochrome = true
		)
public class OpenCartRunner extends AbstractTestNGCucumberTests{

}
