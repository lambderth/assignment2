package org.example.support;

import org.openqa.selenium.WebDriver;

public abstract class BaseUiTest {

    protected WebDriver driver() {
        return DriverManager.get();
    }
}

