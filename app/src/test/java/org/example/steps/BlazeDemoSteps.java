package org.example.steps;

import io.cucumber.java.en.*;
import org.example.pages.BlazeDemoHomePage;
import org.example.pages.BlazeDemoResultsPage;
import org.example.pages.BlazeDemoPaymentPage;
import org.example.pages.BlazeDemoConfirmationPage;
import org.example.support.BaseUiTest;
import org.junit.Assert;
import java.util.List;
import java.util.ArrayList;

public class BlazeDemoSteps extends BaseUiTest {

    List<String> bookingIds = new ArrayList<>();
    private BlazeDemoHomePage blazeDemoHomePage;
    private BlazeDemoResultsPage blazeDemoResultsPage;
    private BlazeDemoPaymentPage blazeDemoPaymentPage;
    private BlazeDemoConfirmationPage blazeDemoConfirmationPage;

    @Given("I open the Blazedemo home page")
    public void i_open_the_blazedemo_home_page() {
        blazeDemoHomePage = new BlazeDemoHomePage(driver());
    }

    @When("I book 5 flights")
    public void i_book_5_flights() {
        for(int i = 0; i < 5; i++) {
            blazeDemoHomePage.openHome();
            blazeDemoResultsPage = blazeDemoHomePage.clickFindFlightsButton();
            blazeDemoPaymentPage = blazeDemoResultsPage.clickChooseThisFlightButtons(i);
            blazeDemoConfirmationPage = blazeDemoPaymentPage.fillDetails();
            Assert.assertEquals("Thank you for your purchase today!", blazeDemoConfirmationPage.getHeader());
            bookingIds.add(blazeDemoConfirmationPage.getIdText());
        }
    }

    @Then("I should see all the booking ID's")
    public void i_should_see_all_the_booking_id_s() {
        System.out.println("All the booking ID's:");
        for(String bookingId : bookingIds) {
            System.out.println(bookingId);
        }
    }
}

