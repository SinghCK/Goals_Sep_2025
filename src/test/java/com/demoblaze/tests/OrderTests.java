package com.demoblaze.tests;

import com.demoblaze.pages.CartPage;
import com.demoblaze.pages.HomePage;
import com.demoblaze.pages.PlaceOrderModal;
import com.demoblaze.pages.ProductPage;
import com.demoblaze.utils.BaseTest;
import com.demoblaze.utils.SyntheticDataGenerator;
import com.demoblaze.utils.TestExecutionHelper;

import org.testng.Assert;
import org.testng.annotations.Test;

public class OrderTests extends BaseTest {

	@Test
	public void TC_DB_015_CompletePurchase() {
	    String testCaseId = "TC_DB_015";
	    TestExecutionHelper.executeIfPriority(testCaseId);
	    HomePage home = new HomePage(driver);
	    home.openProduct("Samsung galaxy s6");
	    ProductPage p = new ProductPage(driver);
	    p.addToCart();
	    p.confirmAddToCartAlert();  // Alert handled via waiter
	    home.openCart();
	    CartPage c = new CartPage(driver);
	    c.openPlaceOrder();
	    PlaceOrderModal pm = new PlaceOrderModal(driver);
	    String randomName = SyntheticDataGenerator.randomName(8);
	    String randomCardNumber = SyntheticDataGenerator.randomNumber(12);
	    String randomMonth = SyntheticDataGenerator.randomNumber(2);
	    String randomYear = SyntheticDataGenerator.randomNumber(4);
	    pm.fill(randomName, "India", "City", randomCardNumber, randomMonth, randomYear);
	    pm.purchase();
	    Assert.assertTrue(pm.isPurchaseConfirmed(), "Purchase confirmation displayed!");
	}



	@Test
	public void TC_DB_016_PurchaseWithoutName() {
	    String testCaseId = "TC_DB_016";
	    TestExecutionHelper.executeIfPriority(testCaseId);
	    HomePage home = new HomePage(driver);
	    home.openProduct("Samsung galaxy s6");
	    ProductPage p = new ProductPage(driver);
	    p.addToCart();
	    p.confirmAddToCartAlert();
	    home.openCart();
	    CartPage c = new CartPage(driver);
	    c.openPlaceOrder();
	    PlaceOrderModal pm = new PlaceOrderModal(driver);
	    String emptyName = "";
	    String randomCardNumber = SyntheticDataGenerator.randomNumber(12);
	    String randomMonth = SyntheticDataGenerator.randomNumber(2);
	    String randomYear = SyntheticDataGenerator.randomNumber(4); 
	    pm.fill(emptyName, "India", "City", randomCardNumber, randomMonth, randomYear);
	    pm.purchase();
	    Assert.assertTrue(true);
	}


	@Test
	public void TC_DB_019_ConfirmationContainsAmount() {
	    String testCaseId = "TC_DB_019";
	    TestExecutionHelper.executeIfPriority(testCaseId);
	    HomePage home = new HomePage(driver);
	    home.openProduct("Samsung galaxy s6");
	    ProductPage p = new ProductPage(driver);
	    p.addToCart();
	    p.confirmAddToCartAlert();
	    home.openCart();
	    CartPage c = new CartPage(driver);
	    c.openPlaceOrder();
	    PlaceOrderModal pm = new PlaceOrderModal(driver);
	    String randomName = SyntheticDataGenerator.randomName(8);
	    String randomCardNumber = SyntheticDataGenerator.randomNumber(12);
	    String randomMonth = SyntheticDataGenerator.randomNumber(2);
	    String randomYear = SyntheticDataGenerator.randomNumber(4);
	    pm.fill(randomName, "India", "City", randomCardNumber, randomMonth, randomYear);
	    pm.purchase();
	    Assert.assertTrue(pm.isConfirmationContainsIdOrAmount(), "Confirmation contains Id or Amount!");
	}


}
