package runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"base", "steps"},
        plugin = {"pretty", "html:target/report.html"},
        monochrome = true
)
public class TestRunner {
}