
package com.Bookflight.pom;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    // Locators
    By close = By.xpath("//span[@data-cy='closeModal']");
    By roundTripButton = By.xpath("//li[@data-cy='roundTrip']");
    By sourceCity = By.id("fromCity");
    By sourceSearchBox = By.xpath("//input[@placeholder='From']");
    By destinationCity = By.id("toCity");
    By destinationSearchBox = By.xpath("//input[@placeholder='To']");
    By searchButton = By.xpath("//a[contains(@class,'widgetSearchBtn')]");
    By closeAIChatBot = By.xpath("//img[@alt='minimize']");
    By coachMark = By.xpath("//span[@class='coachmark']");

    // Close all popups
    public void closePopUp() {

        try {
            wait.until(ExpectedConditions.elementToBeClickable(close)).click();
        } catch (Exception e) {
            System.out.println("Main popup not displayed.");
        }

        try {
            wait.until(ExpectedConditions.elementToBeClickable(closeAIChatBot)).click();
        } catch (Exception e) {
            System.out.println("AI Chatbot not displayed.");
        }

        try {
            wait.until(ExpectedConditions.elementToBeClickable(coachMark)).click();
        } catch (Exception e) {
            System.out.println("Coachmark not displayed.");
        }
    }

    // Select Round Trip
    public void clickRoundTrip() {
        wait.until(ExpectedConditions.elementToBeClickable(roundTripButton))
                .click();
    }

    // Enter Source City
    public void enterSourceCity() {

        wait.until(ExpectedConditions.elementToBeClickable(sourceCity))
                .click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(sourceSearchBox))
                .sendKeys("Pune");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[normalize-space()='PNQ']")))
                .click();
    }

    // Enter Destination City
    public void enterDestinationCity() {

        wait.until(ExpectedConditions.elementToBeClickable(destinationCity))
                .click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(destinationSearchBox))
                .sendKeys("Delhi");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[normalize-space()='DEL']")))
                .click();
    }

    // Select Departure Date
    public void startDate(String date) {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@aria-label='" + date + "']")))
                .click();
    }

    // Select Return Date
    public void returnDate(String date) {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@aria-label='" + date + "']")))
                .click();
    }

    // Click Search Button
    public void clickSearchButton() {

        wait.until(ExpectedConditions.elementToBeClickable(searchButton))
                .click();
    }
}

