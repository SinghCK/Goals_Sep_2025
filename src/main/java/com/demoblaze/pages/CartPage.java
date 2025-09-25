package com.demoblaze.pages;

import com.demoblaze.utils.Waiter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class CartPage {
    private final WebDriver driver;
    private final Waiter waiter;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.waiter = new Waiter(driver);
    }
    
    private final By nameInput = By.id("name");
    private final List<By> rows = Arrays.asList(
            By.xpath("//tr[@class='success']"),
            By.id("tbodyid")
    );

    private final List<By> placeOrderBtnLocators = Arrays.asList(
            By.xpath("//button[text()='Place Order']"),
            By.cssSelector("button[data-target='#orderModal']")
    );

    private final List<By> deleteBtnLocators = Arrays.asList(
            By.xpath("//a[text()='Delete']"),
            By.cssSelector("a[onClick*='deleteItem']")
    );
    
    private final List<By> cartHeaderLocators = Arrays.asList(
            By.xpath("//h2[text()='Products']"),
            By.cssSelector("div[class*='col-lg-8']")
    );

    public boolean isCartPageVisible() {
        return !waiter.visibleFromList(cartHeaderLocators, 5).getText().isEmpty();
    }

    public List<WebElement> cartRows() {
        for (By locator : rows) {
            List<WebElement> elements = driver.findElements(locator);
            if (!elements.isEmpty()) {
                return elements;
            }
        }
        return Collections.emptyList();
    }

    public void openPlaceOrder() {
        WebElement element = waiter.clickableFromList(placeOrderBtnLocators);
        element.click();
    }

    public void deleteFirst() {
        WebElement element = waiter.clickableFromList(deleteBtnLocators);
        element.click();
    }
    
    public boolean isPlaceOrderPopupVisible() {
        return waiter.visible(nameInput) != null;
    }
}
