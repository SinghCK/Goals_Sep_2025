package com.demoblaze.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SelfHealingElementFinder {
	private WebDriver driver;

    public SelfHealingElementFinder(WebDriver driver) {
        this.driver = driver;
    }
    public WebElement findElement(List<By> locators) {
        for (By locator : locators) {
            try {
                WebElement element = driver.findElement(locator);
                System.out.println("[INFO] Element found using locator: " + locator);
                return element;
            } catch (NoSuchElementException e) {
                System.out.println("[WARN] Failed to find element using: " + locator);
            }
        }
        throw new NoSuchElementException("Element not found using any provided locator strategies");
    }

}
