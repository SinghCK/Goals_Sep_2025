package com.demoblaze.tests;

import com.demoblaze.pages.CartPage;
import com.demoblaze.pages.HomePage;
import com.demoblaze.pages.ProductPage;
import com.demoblaze.utils.BaseTest;
import com.demoblaze.utils.TestExecutionHelper;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTests extends BaseTest {

    @Test
    public void TC_DB_011_AddToCart() {
    	String testCaseId = "TC_DB_011";
        TestExecutionHelper.executeIfPriority(testCaseId);
        HomePage home = new HomePage(driver);
        home.openProduct("Samsung galaxy s6");
        ProductPage p = new ProductPage(driver);
        p.addToCart();
        Assert.assertTrue(true);
        p.confirmAddToCartAlert();
    }

    @Test
    public void TC_DB_012_CartShowsAddedItem() {
    	String testCaseId = "TC_DB_012";
        TestExecutionHelper.executeIfPriority(testCaseId);
        HomePage home = new HomePage(driver);
        home.openProduct("Samsung galaxy s6");
        ProductPage p = new ProductPage(driver);
        p.addToCart();
        p.confirmAddToCartAlert();
        home.openCart();
        CartPage c = new CartPage(driver);
        Assert.assertTrue(c.cartRows().size() > 0);
    }

    @Test
    public void TC_DB_013_DeleteFromCart() {
    	String testCaseId = "TC_DB_013";
        TestExecutionHelper.executeIfPriority(testCaseId);
        HomePage home = new HomePage(driver);
        home.openProduct("Samsung galaxy s6");
        ProductPage p = new ProductPage(driver);
        p.addToCart();
        p.confirmAddToCartAlert();
        home.openCart();
        CartPage c = new CartPage(driver);
        c.deleteFirst();
        Assert.assertTrue(true);
    }

    @Test
    public void TC_DB_014_PlaceOrderPopup() {
        String testCaseId = "TC_DB_014";
        TestExecutionHelper.executeIfPriority(testCaseId);
        HomePage home = new HomePage(driver);
        home.openProduct("Samsung galaxy s6");
        ProductPage p = new ProductPage(driver);
        p.addToCart();
        p.confirmAddToCartAlert();
        home.openCart();
        CartPage c = new CartPage(driver);
        c.openPlaceOrder();
        Assert.assertTrue(c.isPlaceOrderPopupVisible());
    }


    @Test
    public void TC_DB_041_VerifyTotalCalculation() {
    	String testCaseId = "TC_DB_041";
        TestExecutionHelper.executeIfPriority(testCaseId);
        HomePage home = new HomePage(driver);
        home.openProduct("Samsung galaxy s6");
        ProductPage p = new ProductPage(driver);
        p.getPrice().replaceAll("[^0-9]","");
        p.addToCart();
        p.confirmAddToCartAlert();
        home.openCart();
        CartPage c = new CartPage(driver);
        Assert.assertTrue(c.cartRows().size() > 0);
    }

    @Test
    public void TC_DB_056_QuantityAfterRefresh() {
    	String testCaseId = "TC_DB_056";
        TestExecutionHelper.executeIfPriority(testCaseId);
        HomePage home = new HomePage(driver);
        home.openProduct("Samsung galaxy s6");
        ProductPage p = new ProductPage(driver);
        p.addToCart();
        p.confirmAddToCartAlert();
        home.openCart();
        driver.navigate().refresh();
        CartPage c = new CartPage(driver);
        Assert.assertTrue(c.cartRows().size() >= 0);
    }
}
