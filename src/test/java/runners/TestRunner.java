package runners;
import io.cucumber.testng.*;
@CucumberOptions(features = "src/test/resources/features", glue = "steps", plugin = {"pretty", "html:target/cucumber.html"})
public class TestRunner extends AbstractTestNGCucumberTests { }
