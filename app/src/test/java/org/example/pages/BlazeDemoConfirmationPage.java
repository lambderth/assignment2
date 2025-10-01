package org.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BlazeDemoConfirmationPage extends AbstractComponents {

    public BlazeDemoConfirmationPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(tagName = "h1")
    private WebElement header;

    @FindBy(xpath = "//tbody/tr/td[2]")
    private WebElement idText;

    public String getHeader() {
        return waitForVisible(header).getText();
    }

    public String getIdText() {
        return waitForVisible(idText).getText();
    }
}

