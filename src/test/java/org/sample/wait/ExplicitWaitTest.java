package org.sample.wait;

import net.serenitybdd.core.pages.WebElementFacade;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Test cases for ExplicitWait utility using Selenium WebDriverWait.
 */
public class ExplicitWaitTest {

    @Test
    @DisplayName("Should wait for element text to match expected value")
    public void testWaitForElementTextToChangeSuccess() {
        WebElementFacade element = mock(WebElementFacade.class);
        WebDriver driver = mock(WebDriver.class);

        when(element.getText()).thenReturn("Loading", "Loading", "Success");

        assertDoesNotThrow(() -> {
            ExplicitWait.waitForElementTextToChange(element, driver, "Success");
        });
    }

    @Test
    @DisplayName("Should throw TimeoutException if text never matches")
    public void testWaitForElementTextToChangeTimeout() {
        WebElementFacade element = mock(WebElementFacade.class);
        WebDriver driver = mock(WebDriver.class);

        when(element.getText()).thenReturn("Loading");

        TimeoutException exception = assertThrows(TimeoutException.class, () -> {
            ExplicitWait.waitForElementTextToChange(element, driver, "Success");
        });

        assertTrue(exception.getMessage().contains("Timed out"));
    }

    @Test
    @DisplayName("Should match text immediately if it already matches")
    public void testWaitForElementTextToChangeImmediate() {
        WebElementFacade element = mock(WebElementFacade.class);
        WebDriver driver = mock(WebDriver.class);

        when(element.getText()).thenReturn("Success");

        assertDoesNotThrow(() -> {
            ExplicitWait.waitForElementTextToChange(element, driver, "Success");
        });
    }
}

