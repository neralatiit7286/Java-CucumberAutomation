package StepDefinitions;

import org.junit.runner.RunWith;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.Cucumber;

@RunWith(Cucumber.class)
@io.cucumber.junit.CucumberOptions(features="src/test/resources/Features", glue={"StepDefinitions"},
monochrome = true,
plugin={"pretty", "html:target/HtmlReports/report.html"},
tags="@smoketest"
)
//plugin={"pretty", "json:target/JSONReports/report.json"})
public class TestRunner {

}
