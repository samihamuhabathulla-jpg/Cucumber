package RunnerClass;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


	@CucumberOptions(plugin= {"pretty","html:target/cucumber-reports/Cucumber.html"
	},
    features="D:\\TestNG\\seleniumTestNG\\Cucumber_Project\\src\\test\\resources\\feature\\Login.feature",
    glue ="StepDefinition")

public class TestNGRunner extends AbstractTestNGCucumberTests{
	
}

