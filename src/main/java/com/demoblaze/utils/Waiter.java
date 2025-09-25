package com.demoblaze.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Waiter {
    private final WebDriver driver;
    private final int defaultTimeout = 10;
    
    public Waiter(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement visible(By by, int seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds))
                .until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    public WebElement visible(By by) {
        return visible(by, defaultTimeout);
    }

    public WebElement clickable(By by, int seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds))
                .until(ExpectedConditions.elementToBeClickable(by));
    }

    public WebElement clickable(By by) {
        return clickable(by, defaultTimeout);
    }

    public WebElement present(By by, int seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds))
                .until(ExpectedConditions.presenceOfElementLocated(by));
    }

    public WebElement present(By by) {
        return present(by, defaultTimeout);
    }

    public boolean invisible(By by, int seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds))
                .until(ExpectedConditions.invisibilityOfElementLocated(by));
    }

    public boolean invisible(By by) {
        return invisible(by, defaultTimeout);
    }

    public boolean alertPresent(int seconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(seconds))
                    .until(ExpectedConditions.alertIsPresent());
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean alertPresent() {
        return alertPresent(defaultTimeout);
    }

    public WebElement clickableFromList(List<By> locators, int seconds) {
        for (By locator : locators) {
            try {
                return clickable(locator, seconds);
            } catch (Exception ignored) {
                // Try next locator
            }
        }
        throw new RuntimeException("No clickable element found in the list: " + locators);
    }

    public WebElement visibleFromList(List<By> locators, int seconds) {
        for (By locator : locators) {
            try {
                return visible(locator, seconds);
            } catch (Exception ignored) {
                // Try next locator
            }
        }
        throw new RuntimeException("No visible element found in the list: " + locators);
    }

    public WebElement presentFromList(List<By> locators, int seconds) {
        for (By locator : locators) {
            try {
                return present(locator, seconds);
            } catch (Exception ignored) {
                // Try next locator
            }
        }
        throw new RuntimeException("No present element found in the list: " + locators);
    }

    public WebElement clickableFromList(List<By> locators) {
        return clickableFromList(locators, defaultTimeout);
    }

    public WebElement visibleFromList(List<By> locators) {
        return visibleFromList(locators, defaultTimeout);
    }

    public WebElement presentFromList(List<By> locators) {
        return presentFromList(locators, defaultTimeout);
    }
    
    public void acceptAlert() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(defaultTimeout));
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }

    public void dismissAlert() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(defaultTimeout));
        wait.until(ExpectedConditions.alertIsPresent()).dismiss();
    }

}
