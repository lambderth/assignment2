Feature: End to End Flight Booking

  Scenario: Book a Flight
    Given I open the Blazedemo home page
    When I book 5 flights
    Then I should see all the booking ID's

