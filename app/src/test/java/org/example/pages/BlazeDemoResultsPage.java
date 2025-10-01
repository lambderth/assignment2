package org.example.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BlazeDemoResultsPage extends AbstractComponents {

    public BlazeDemoResultsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@value='Choose This Flight']")
    private List<WebElement> chooseThisFlightButtons;

    public BlazeDemoPaymentPage clickChooseThisFlightButtons(int index) {
        safeClick(waitForVisible(chooseThisFlightButtons.get(index)));
        return new BlazeDemoPaymentPage(driver);
    }
}

