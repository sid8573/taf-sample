package org.sample.wait;

import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

/**
 * Utility class for explicit waits on web elements using Selenium WebDriverWait.
 */
public class ExplicitWait {

    private static final int TOTAL_WAIT_TIME_SECONDS = 5;
    private static final int POLLING_INTERVAL_SECONDS = 1;

    /**
     * Waits for an element's text to change to a specific value.
     * Uses Selenium WebDriverWait with polling every second for up to 5 seconds.
     *
     * @param element the WebElementFacade to wait for
     * @param driver the WebDriver instance
     * @param expectedText the expected text value
     * @throws org.openqa.selenium.TimeoutException if the text does not match within 5 seconds
     */
    public static void waitForElementTextToChange(WebElementFacade element, WebDriver driver, String expectedText) {
        WebDriverWait wait = new WebDriverWait(driver,
            Duration.ofSeconds(TOTAL_WAIT_TIME_SECONDS),
            Duration.ofSeconds(POLLING_INTERVAL_SECONDS));

        wait.until(ExpectedConditions.textToBePresentInElement(element, expectedText));
    }
}

