package RunnerClass;
import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
	@RunWith(Cucumber.class)
	@CucumberOptions(
		    plugin={"pretty", "html:target/cucumber-report.html"},
		    features="src/test/resources/feature/Login.feature",
		    tags="@ValidLogin",
		    glue="StepDefinition"
		)
	
	public class JUnitRunner{
		
	}
	
