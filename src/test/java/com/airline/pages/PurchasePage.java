package com.airline.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PurchasePage {

    WebDriver driver;

    public PurchasePage(WebDriver driver) {
        this.driver = driver;
    }

    By name = By.id("inputName");
    By address = By.id("address");
    By city = By.id("city");
    By purchaseBtn = By.cssSelector("input[type='submit']");

    public void enterDetails() {
        driver.findElement(name).sendKeys("Martin");
        driver.findElement(address).sendKeys("Chennai");
        driver.findElement(city).sendKeys("Chennai");
    }

    public void clickPurchase() {
        driver.findElement(purchaseBtn).click();
    }
}