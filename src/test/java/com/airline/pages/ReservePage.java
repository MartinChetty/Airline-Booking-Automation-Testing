package com.airline.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ReservePage {

    WebDriver driver;

    public ReservePage(WebDriver driver) {
        this.driver = driver;
    }

    // Select first flight
    By chooseFlight = By.cssSelector("input[value='Choose This Flight']");

    public void selectFlight() {
        driver.findElement(chooseFlight).click();
    }
}