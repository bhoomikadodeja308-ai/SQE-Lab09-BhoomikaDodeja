package com.sqelab.lab09;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.sqelab.lab09.pages.DiscountPage;

class DiscountTest {

    private WebDriver driver;
    private DiscountPage discountPage;

    @BeforeEach
    void openBrowser() {
        driver = new ChromeDriver();
        discountPage = new DiscountPage(driver);
        discountPage.open();
    }

    @AfterEach
    void closeBrowser() {
        driver.quit();
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/discount-data.csv", numLinesToSkip = 1)
    void testDiscount(String amount, String expected) {
        discountPage.enterAmount(amount);
        discountPage.calculate();

        assertEquals(expected, discountPage.getResult());
    }
}