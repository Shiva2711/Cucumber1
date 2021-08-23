package cucumberOptions;

import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;
import cucumber.api.testng.AbstractTestNGCucumberTests;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = "C:\\Users\\rshiv\\PD\\Automation\\src\\test\\java\\features\\tags.feature",
		
		glue = "stepDefination, tagsStep",
		
		//format = {"pretty" , "html: test-outout" , "jason: jason_output/cucumber.jason" , "junit: junit_xml/cucumber.xml"},  // To generate different reporting option
		
		monochrome = true,  //Generate readable format console output
		
		strict = true, // It will fail if any step is not defined in Step Defention
		
		dryRun = false  // check whether any mapping is proper between feature file and step definition file
		
		//tags = {"@Smoke" , "@Regression" , "@EndtoEnd"}
		)

public class TestRunner extends AbstractTestNGCucumberTests {
	

}
