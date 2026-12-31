

package com.sqelab.lab09;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.sqelab.lab09.pages.TicketPage;

class TicketTest {

    private WebDriver driver;
    private TicketPage ticketPage;

    @BeforeEach
    void openBrowser() {
        driver = new ChromeDriver();
        ticketPage = new TicketPage(driver);
        ticketPage.open();
    }

    @AfterEach
    void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/ticket-data.csv", numLinesToSkip = 1)
    void testTicketBooking(String name, String seats, String promo, String expected)
            throws Throwable {

        try {
            ticketPage.enterName(name);
            ticketPage.enterSeats(seats);
            ticketPage.enterPromo(promo);
            ticketPage.bookTicket();

            assertEquals(expected, ticketPage.getResult());

        } catch (Throwable error) {
            try {
                saveFailureScreenshot();
            } catch (Exception screenshotError) {
                error.addSuppressed(screenshotError);
            }
            throw error;
        }
    }

    private void saveFailureScreenshot() throws Exception {
        File screenshot = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        Path folder = Path.of("target", "screenshots");
        Files.createDirectories(folder);

        Files.copy(
                screenshot.toPath(),
                folder.resolve("TicketTest_Failure.png"),
                StandardCopyOption.REPLACE_EXISTING);
    }
}
