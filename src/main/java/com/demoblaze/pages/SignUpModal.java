package com.demoblaze.pages;

import com.demoblaze.utils.Waiter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.Arrays;
import java.util.List;

public class SignUpModal {
    private final WebDriver driver;
    private final Waiter waiter;

    public SignUpModal(WebDriver driver) {
        this.driver = driver;
        this.waiter = new Waiter(driver);
    }

    private final List<By> usernameLocators = Arrays.asList(
            By.id("sign-username"),
            By.xpath("//label[@for='sign-username']/following-sibling::input")
    );

    private final List<By> passwordLocators = Arrays.asList(
            By.id("sign-password"),
            By.xpath("//label[@for='sign-password']/following-sibling::input")
    );

    private final List<By> signBtnLocators = Arrays.asList(
            By.xpath("//button[text()='Sign up']"),
            By.cssSelector("button[onclick*='register']")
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
        WebElement e = waiter.clickableFromList(signBtnLocators);
        e.click();
    }
}
