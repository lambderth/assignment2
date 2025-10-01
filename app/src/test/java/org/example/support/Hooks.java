package org.example.support;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    @Before
    public void beforeScenario() {
        DriverManager.start();
    }

    @After
    public void afterScenario() {
        DriverManager.stop();
    }
}

