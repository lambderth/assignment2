package org.example.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.example.pages.GoogleHomePage;
import org.example.support.BaseUiTest;
import org.junit.Assert;

public class GoogleSteps extends BaseUiTest {

    private GoogleHomePage googleHomePage;

    @Given("I open the Google home page")
    public void i_open_the_google_home_page() {
        googleHomePage = new GoogleHomePage(driver());
        googleHomePage.openHome();
    }

    @Then("I should see the Google search input")
    public void i_should_see_the_google_search_input() {
        Assert.assertTrue("Search input should be visible", googleHomePage.isSearchVisible());
    }
}

