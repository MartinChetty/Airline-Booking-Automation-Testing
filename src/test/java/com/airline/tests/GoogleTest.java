package com.airline.tests;

import org.testng.annotations.Test;
import com.airline.pages.*;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.testng.Assert;

public class GoogleTest extends BaseTest {

    @Test
    public void testCompleteBookingFlow() {

        // Home Page
        HomePage home = new HomePage(driver);
        home.selectFromCity("Boston");
        home.selectToCity("New York");
        home.clickFindFlights();

        // Reserve Page
        ReservePage reserve = new ReservePage(driver);
        reserve.selectFlight();

        // Purchase Page
        PurchasePage purchase = new PurchasePage(driver);
        purchase.enterDetails();
        purchase.clickPurchase();

        // ✅ WAIT for confirmation (IMPORTANT FIX)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.tagName("body"),
                "Thank you for your purchase today!"
        ));

        // ✅ Assertion
        String bodyText = driver.findElement(By.tagName("body")).getText();
        Assert.assertTrue(bodyText.contains("Thank you for your purchase today!"));

        System.out.println("Booking successful - Assertion passed");
    }
}