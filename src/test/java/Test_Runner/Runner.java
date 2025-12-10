package Test_Runner;

import org.testng.annotations.Listeners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions( features = "src/test/java/Features",
				  glue = {"Stepdefs", "Hooks"},
				  plugin = {"pretty","html:target/Cucumber_Report/Test1.html"}
)
@Listeners(Test_Runner.Test_Listeners.class)
public class Runner extends AbstractTestNGCucumberTests {

}
