package org.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BlazeDemoPaymentPage extends AbstractComponents {

    public BlazeDemoPaymentPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "inputName")
    private WebElement nameInput;

    @FindBy(id = "address")
    private WebElement addressInput;

    @FindBy(id = "city")
    private WebElement cityInput;

    @FindBy(id = "state")
    private WebElement stateInput;

    @FindBy(id = "zipCode")
    private WebElement zipCodeInput;

    @FindBy(id = "creditCardNumber")
    private WebElement creditCardNumberInput;

    @FindBy(id = "creditCardMonth")
    private WebElement monthInput;

    @FindBy(id = "creditCardYear")
    private WebElement yearInput;

    @FindBy(id = "nameOnCard")
    private WebElement nameOnCardInput;

    @FindBy(xpath = "//input[@type='submit']")
    private WebElement purchaseFlightButton;

    public BlazeDemoConfirmationPage fillDetails() {
        nameInput.sendKeys("John Doe");
        addressInput.sendKeys("123 Main St");
        cityInput.sendKeys("Anytown");
        stateInput.sendKeys("CA");
        zipCodeInput.sendKeys("12345");
        creditCardNumberInput.sendKeys("1234567890");
        monthInput.sendKeys("12");
        yearInput.sendKeys("2025");
        nameOnCardInput.sendKeys("John Doe");

        safeClick(purchaseFlightButton);
        return new BlazeDemoConfirmationPage(driver);
    }
}

