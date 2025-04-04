package Cucumber;
import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/shagan/Dinshagan.feature",  // Update with your feature file location
    glue = "Cucumber", // Update with your step definition package
    plugin = {"pretty", "html:target/cucumber-reports.html"},
    monochrome = true
    )

public class MYrunner {
}
