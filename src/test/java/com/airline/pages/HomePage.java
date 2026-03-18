package com.airline.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.airline.pages.HomePage;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    By fromCity = By.name("fromPort");
    By toCity = By.name("toPort");
    By findFlightsButton = By.cssSelector("input[type='submit']");

    public void selectFromCity(String from) {
        driver.findElement(fromCity).sendKeys(from);
    }

    public void selectToCity(String to) {
        driver.findElement(toCity).sendKeys(to);
    }

    public void clickFindFlights() {
        driver.findElement(findFlightsButton).click();
    }
}