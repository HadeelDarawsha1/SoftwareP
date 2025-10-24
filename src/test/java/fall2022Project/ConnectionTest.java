package fall2022Project;
import static org.junit.Assert.assertTrue;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.CucumberOptions.SnippetType;


@RunWith(Cucumber.class)
@CucumberOptions
(plugin= {"html: target/cucumber.html"} ,features="use-cases", glue="fall2022Project")






public class ConnectionTest {

}
