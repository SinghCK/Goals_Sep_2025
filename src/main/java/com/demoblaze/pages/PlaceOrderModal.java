package com.demoblaze.pages;

import com.demoblaze.utils.Waiter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.Arrays;
import java.util.List;

public class PlaceOrderModal {
    private final WebDriver driver;
    private final Waiter waiter;

    public PlaceOrderModal(WebDriver driver) {
        this.driver = driver;
        this.waiter = new Waiter(driver);
    }

    private final List<By> nameLocators = Arrays.asList(
            By.id("name"),
            By.xpath("//label[@for='name']/following-sibling::input")
    );

    private final List<By> countryLocators = Arrays.asList(
            By.id("country"),
            By.xpath("//label[@for='country']/following-sibling::input")
    );

    private final List<By> cityLocators = Arrays.asList(
            By.id("city"),
            By.xpath("//label[@for='city']/following-sibling::input")
    );

    private final List<By> cardLocators = Arrays.asList(
            By.id("card"),
            By.xpath("//label[@for='card']/following-sibling::input")
    );

    private final List<By> monthLocators = Arrays.asList(
            By.id("month"),
            By.xpath("//label[@for='month']/following-sibling::input")
    );

    private final List<By> yearLocators = Arrays.asList(
            By.id("year"),
            By.name("year"),
            By.cssSelector("input[id*='year']")
    );

    private final List<By> purchaseBtnLocators = Arrays.asList(
            By.xpath("//button[text()='Purchase']"),
            By.cssSelector("button[onclick*='purchase']")
    );
    
    private final List<By> confirmationLocators = Arrays.asList(
            By.xpath("//h2[contains(.,'Thank you')]"),
            By.xpath("//p[contains(.,'Thank you')]")
    );

    public void fill(String n, String c, String ci, String cd, String m, String y) {
        WebElement e;
        e = waiter.visibleFromList(nameLocators);
        e.sendKeys(n);
        e = waiter.visibleFromList(countryLocators);
        e.sendKeys(c);
        e = waiter.visibleFromList(cityLocators);
        e.sendKeys(ci);
        e = waiter.visibleFromList(cardLocators);
        e.sendKeys(cd);
        e = waiter.visibleFromList(monthLocators);
        e.sendKeys(m);
        e = waiter.visibleFromList(yearLocators);
        e.sendKeys(y);
    }

    public void purchase() {
        WebElement e = waiter.clickableFromList(purchaseBtnLocators);
        e.click();
    }
    
    public boolean isPurchaseConfirmed() {
        for (By locator : confirmationLocators) {
            if (!driver.findElements(locator).isEmpty()) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isConfirmationContainsIdOrAmount() {
        List<By> confirmationLocators = Arrays.asList(
            By.xpath("//p[contains(.,'Id')]"),
            By.xpath("//p[contains(.,'Amount')]")
        );

        for (By locator : confirmationLocators) {
            if (!driver.findElements(locator).isEmpty()) {
                return true;
            }
        }
        return false;
    }
}
