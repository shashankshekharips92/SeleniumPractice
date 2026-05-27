package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/AddDelete.feature",
    glue = {"stepDefinitions", "base"},
    plugin = "pretty"
    //monochrome = true
)
public class testRunner {
}
