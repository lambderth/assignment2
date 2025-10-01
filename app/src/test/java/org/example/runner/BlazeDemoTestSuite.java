package org.example.runner;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/e2e_flight_booking.feature",
        glue = {"org.example.steps", "org.example.support"},
        plugin = {"pretty"}
)
public class BlazeDemoTestSuite {
}

