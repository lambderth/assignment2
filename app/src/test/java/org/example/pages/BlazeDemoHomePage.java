package org.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BlazeDemoHomePage extends AbstractComponents {

    public BlazeDemoHomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void openHome() {
        driver.get("https://www.blazedemo.com/");
    }

    @FindBy(tagName = "h1")
    private WebElement header;

    @FindBy(tagName = "input")
    private WebElement findFlightsButton;

    public String getHeaderText() {
        return waitForVisible(header).getText();
    }

    public BlazeDemoResultsPage clickFindFlightsButton() {
        safeClick(waitForVisible(findFlightsButton));
        return new BlazeDemoResultsPage(driver);
    }
}

