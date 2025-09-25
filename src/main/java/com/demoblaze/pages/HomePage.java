package com.demoblaze.pages;

import com.demoblaze.utils.Waiter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.Arrays;
import java.util.List;

public class HomePage {
    private final WebDriver driver;
    private final Waiter waiter;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.waiter = new Waiter(driver);
    }

    private final List<By> signUpLocators = Arrays.asList(
            By.id("signin2"),
            By.xpath("//a[contains(.,'Sign up')]"),
            By.cssSelector("a[data-target='#signInModal']"),
            By.xpath("//a[text()='Sign up']")
    );

    private final List<By> loginLocators = Arrays.asList(
            By.id("login2"),
            By.xpath("//a[contains(.,'Log in')]"),
            By.cssSelector("a[data-target='#logInModal']")
    );

    private final List<By> cartLocators = Arrays.asList(
            By.id("cartur"),
            By.xpath("//a[@id='cartur' or text()='Cart']")
    );

    private final List<By> contactLocators = Arrays.asList(
            By.xpath("//a[text()='Contact']"),
            By.cssSelector("a[data-target='#exampleModal']")
    );

    private final List<By> nextLocators = Arrays.asList(
            By.xpath("//button[text()='Next']"),
            By.xpath("//li[@class='page-item']//button[@id='next2']")
    );

    private final List<By> prevLocators = Arrays.asList(
            By.xpath("//button[text()='Previous']"),
            By.xpath("//li[@class='page-item']//button[@id='prev2']")
    );

    private final List<By> categoryPhonesLocators = Arrays.asList(
            By.linkText("Phones"),
            By.xpath("//a[text()='Phones']")
    );

    private final List<By> productCardsLocators = Arrays.asList(
            By.className("card-title"),
            By.cssSelector(".card-title")
    );
    
    private final List<By> categoryLaptopsLocators = Arrays.asList(
    		By.cssSelector("a[onclick=\"byCat('notebook')\"]"),
    		By.linkText("Laptops")
    	);
    
    private final List<By> categoryMonitorsLocators = Arrays.asList(
    		By.cssSelector("a.list-group-item[onclick=\"byCat('monitor')\"]"),
            By.xpath("//a[@class='list-group-item' and @onclick=\\\"byCat('monitor')\\\"]\"")
    );
    
    private final List<By> homeLinkLocators = Arrays.asList(
            By.xpath("//a[text()='Home ']"),
            By.linkText("Home")
    );
    
    private final List<By> logoLocators = Arrays.asList(
            By.cssSelector("a.navbar-brand"),
            By.xpath("//a[contains(@class,'navbar-brand')]")
    );

    public void clickLogo() {
        waiter.clickableFromList(logoLocators).click();
    }

    
    public void navigateHome() {
        waiter.clickableFromList(homeLinkLocators).click();
    }

    public void openSignUp() {
        waiter.clickableFromList(signUpLocators).click();
    }

    public void openLogin() {
        waiter.clickableFromList(loginLocators).click();
    }

    public void openCart() {
        waiter.clickableFromList(cartLocators).click();
    }

    public void openContact() {
        waiter.clickableFromList(contactLocators).click();
    }

    public void nextPage() {
        waiter.clickableFromList(nextLocators).click();
    }

    public void prevPage() {
        waiter.clickableFromList(prevLocators).click();
    }

    public void openProduct(String productName) {
        List<By> productLocators = Arrays.asList(
                By.linkText(productName),
                By.xpath("//a[contains(.,'" + productName + "')]"),
                By.cssSelector("a[href*='prod.html']")
        );
        waiter.clickableFromList(productLocators).click();
    }

    public void selectPhonesCategory() {
        waiter.clickableFromList(categoryPhonesLocators).click();
    }

    public boolean isAnyProductVisible() {
        WebElement e = waiter.visibleFromList(productCardsLocators);
        return e != null;
    }
    
    public void selectLaptopsCategory() {
        waiter.clickableFromList(categoryLaptopsLocators).click();
    }
    
    public void selectMonitorsCategory() {
        waiter.clickableFromList(categoryMonitorsLocators, 10).click();
    }
    
    public void clickNextPage() {
        waiter.clickableFromList(nextLocators, 10).click();
    }
    
    public void clickPrevPage() {
        waiter.clickableFromList(prevLocators, 10).click();
    }


}
