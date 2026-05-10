package RunnerClass;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features/cart.feature",
    glue = "stepdefinitions",
    plugin = {
        "pretty",
        "html:target/cart-report.html",
        "json:target/cart.json"
    },
    monochrome = true,
    tags = "@CartFeature"
)
public class CartRunner extends AbstractTestNGCucumberTests {
}
