package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class GoogleHomePage {

    private final WebDriver driver;

    public GoogleHomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void openHome() {
        driver.get("https://www.google.com/");
    }

    public boolean isSearchVisible() {
        WebElement searchInput = driver.findElement(By.name("q"));
        return searchInput.isDisplayed();
    }
}

