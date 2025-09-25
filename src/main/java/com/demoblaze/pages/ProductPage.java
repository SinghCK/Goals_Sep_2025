package com.demoblaze.pages;

import com.demoblaze.utils.Waiter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.Arrays;
import java.util.List;

public class ProductPage {
    private final WebDriver driver;
    private final Waiter waiter;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.waiter = new Waiter(driver);
    }

    private final List<By> addToCartLocators = Arrays.asList(
            By.linkText("Add to cart"),
            By.cssSelector("a[onClick*='addToCart']")
    );

    private final List<By> priceLocators = Arrays.asList(
            By.xpath("//h3"),
            By.cssSelector("h3[class='price-container']")
    );

    private final List<By> productImageLocators = Arrays.asList(
            By.cssSelector("img[src*='galaxy_s6']"),
            By.xpath("//img[@alt='']")
    );

    private final List<By> imageModalLocators = Arrays.asList(
    		By.cssSelector("#myCarousel-2 img"),
    		By.xpath("//div[@id='myCarousel-2']//img")
    );

    public void addToCart() {
        waiter.clickableFromList(addToCartLocators).click();
    }

    public String getPrice() {
        WebElement e = waiter.visibleFromList(priceLocators);
        return e.getText().trim();
    }

    public void openImage() {
        waiter.clickableFromList(productImageLocators).click();
    }

    public boolean isImageModalVisible() {
        WebElement e = waiter.visibleFromList(imageModalLocators);
        return e != null;
    }
    
    public void confirmAddToCartAlert() {
        waiter.acceptAlert();
    }

}
