package com.Bookflight.testcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.Bookflight.pom.HomePage;

public class TestCases {

    WebDriver driver;

    @BeforeTest
    public void setup() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.makemytrip.com");
    }

    @Test
    public void bookFlight() throws InterruptedException {

        HomePage homePage = new HomePage(driver);

        homePage.closePopUp();
        homePage.clickRoundTrip();

        
        homePage.enterSourceCity();
        homePage.enterDestinationCity();

        homePage.startDate("Thu Aug 27 2026");
        homePage.returnDate("Sat Aug 29 2026");

        homePage.clickSearchButton();
    }
}