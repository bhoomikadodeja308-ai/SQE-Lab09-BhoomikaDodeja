package com.sqelab.lab09.pages;

import java.nio.file.Path;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DiscountPage {

    private WebDriver driver;

    private By amount = By.id("amount");
    private By calculateButton = By.id("calculate");
    private By result = By.id("result");

    public DiscountPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get(Path.of("site", "discount.html").toUri().toString());
    }

    public void enterAmount(String value) {
        driver.findElement(amount).clear();
        driver.findElement(amount).sendKeys(value);
    }

    public void calculate() {
        driver.findElement(calculateButton).click();
    }

    public String getResult() {
        return driver.findElement(result).getText();
    }
}