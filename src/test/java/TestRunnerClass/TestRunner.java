package TestRunnerClass;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

//plugin={"pretty","html:target/HtmlReport/HtmlReports","json:target/JSONReports/report.json",
//"junit:target/JUnitReports/report.xml"}

//for json report = json:target/JSONReports/report.json
//note for json report we need to create folder JSONReports name for above case only

//for junit report = junit:target/JUnitReports/report.xml
//note for junit report we need to create folder JUnitReports name for above case only

@RunWith(Cucumber.class)

@CucumberOptions(features = { "src\\test\\resources\\Features" }, 
                 glue = {"StepDefination" }, 
                 monochrome = true,
                 dryRun = true,
                 plugin = {"json:target/cucumber.json"})

public class TestRunner {

}