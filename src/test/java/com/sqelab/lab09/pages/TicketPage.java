
package com.sqelab.lab09.pages;

import java.nio.file.Path;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TicketPage {

    private WebDriver driver;

    private By name = By.id("name");
    private By seats = By.id("seats");
    private By promo = By.id("promo");
    private By bookButton = By.id("book");
    private By result = By.id("result");

    public TicketPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get(Path.of("site", "ticket.html").toUri().toString());
    }

    public void enterName(String value) {
        driver.findElement(name).clear();
        driver.findElement(name).sendKeys(value == null ? "" : value);
    }

    public void enterSeats(String value) {
        driver.findElement(seats).clear();
        driver.findElement(seats).sendKeys(value == null ? "" : value);
    }

    public void enterPromo(String value) {
        driver.findElement(promo).clear();
        driver.findElement(promo).sendKeys(value == null ? "" : value);
    }

    public void bookTicket() {
        driver.findElement(bookButton).click();
    }

    public String getResult() {
        return driver.findElement(result).getText();
    }
}
