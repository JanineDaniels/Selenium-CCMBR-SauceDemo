package saucedemo.runner;

import io.cucumber.core.backend.CucumberBackendException;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        plugin = {"json:target/cucumber.json",
                "html:target/default-html-reports.html",
                "rerun:target/rerun.txt"
        },


        features = "src/test/resources/features",
        glue = "saucedemo/stepDefs",
        dryRun = false,
        tags = "@wip"
        // "@Login and @Developer"    // run scenarios that match both
        //"@Sanity and not @Teacher"  // exclude certain cases from a selection

)
public class CukesRunner {

}