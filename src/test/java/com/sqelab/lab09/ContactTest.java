package com.sqelab.lab09;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.file.Path;
import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

class ContactTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void openBrowser() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get(Path.of("site", "contact.html").toUri().toString());
    }

    @AfterEach
    void closeBrowser() {
        driver.quit();
    }

    @Test
    void validFormSubmission() {
        driver.findElement(By.id("name")).sendKeys("Bhoomika");
        driver.findElement(By.name("email")).sendKeys("test@gmail.com");
        driver.findElement(By.id("message")).sendKeys("Hello");
        driver.findElement(By.xpath("//button")).click();

        String result = wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.id("result"))).getText();

        assertEquals("Thank you, Bhoomika", result);
    }

    @Test
    void emptyFieldValidation() {
        driver.findElement(By.xpath("//button")).click();

        assertEquals("All fields are required",
                driver.findElement(By.cssSelector("#result")).getText());
    }

    @Test
    void invalidEmailValidation() {
        driver.findElement(By.id("name")).sendKeys("Bhoomika");
        driver.findElement(By.name("email")).sendKeys("invalidemail");
        driver.findElement(By.id("message")).sendKeys("Hello");
        driver.findElement(By.xpath("//button")).click();

        assertEquals("Enter a valid email",
                driver.findElement(By.id("result")).getText());
    }

    @Test
    void aboutPageNavigation() {
        driver.findElement(By.linkText("About Us")).click();

        assertEquals("About Us",
                driver.findElement(By.xpath("//h1")).getText());

        driver.findElement(By.linkText("Back to Contact")).click();

        assertEquals("Contact Us", driver.getTitle());
    }
}
