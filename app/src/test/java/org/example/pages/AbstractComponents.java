package org.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class AbstractComponents {

    protected final WebDriver driver;

    protected AbstractComponents(WebDriver driver) {
        this.driver = driver;
    }

    protected WebElement waitForVisible(WebElement element) {
        return new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOf(element));
    }

    protected void clickWhenClickable(WebElement element) {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(element))
                .click();
    }

    protected void safeClick(WebElement element) {
        try {
            clickWhenClickable(element);
        } catch (Exception first) {
            try {
                new Actions(driver).moveToElement(element).click().perform();
            } catch (Exception second) {
                try {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
                } catch (Exception ignored) {
                    // Intentionally swallow to keep tests flowing; assertions should catch failures later
                }
            }
        }
    }
}

