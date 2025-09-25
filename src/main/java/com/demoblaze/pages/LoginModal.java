package com.demoblaze.pages;

import com.demoblaze.utils.Waiter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.Arrays;
import java.util.List;

public class LoginModal {
    private final WebDriver driver;
    private final Waiter waiter;

    public LoginModal(WebDriver driver) {
        this.driver = driver;
        this.waiter = new Waiter(driver);
    }

    private final List<By> usernameLocators = Arrays.asList(
            By.id("loginusername"),
            By.xpath("//label[@for='log-name']/following-sibling::input")
    );

    private final List<By> passwordLocators = Arrays.asList(
            By.id("loginpassword"),
            By.xpath("//label[@for='log-pass']/following-sibling::input")
    );

    private final List<By> loginBtnLocators = Arrays.asList(
            By.xpath("//button[text()='Log in']"),
            By.cssSelector("button[onClick*='logIn']")
    );

    public void enterUsername(String u) {
        WebElement e = waiter.visibleFromList(usernameLocators);
        e.sendKeys(u);
    }

    public void enterPassword(String p) {
        WebElement e = waiter.visibleFromList(passwordLocators);
        e.sendKeys(p);
    }

    public void submit() {
        WebElement e = waiter.clickableFromList(loginBtnLocators);
        e.click();
    }
}
