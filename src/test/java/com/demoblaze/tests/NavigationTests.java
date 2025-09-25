package com.demoblaze.tests;

import com.demoblaze.pages.CartPage;
import com.demoblaze.pages.HomePage;
import com.demoblaze.utils.BaseTest;
import com.demoblaze.utils.TestExecutionHelper;

import org.testng.Assert;
import org.testng.annotations.Test;

public class NavigationTests extends BaseTest {

	@Test
	public void TC_DB_024_NavigateHome() {
	    String testCaseId = "TC_DB_024";
	    TestExecutionHelper.executeIfPriority(testCaseId);  
	    HomePage home = new HomePage(driver);
	    home.openProduct("Samsung galaxy s6");
	    home.navigateHome();
	    Assert.assertTrue(driver.getCurrentUrl().contains("demoblaze"), "navigate to home page");
	}

	@Test
	public void TC_DB_026_OpenCartPage() {
	    String testCaseId = "TC_DB_026";
	    TestExecutionHelper.executeIfPriority(testCaseId);
	    HomePage home = new HomePage(driver);
	    home.openCart();
	    CartPage cart = new CartPage(driver);
	    Assert.assertTrue(cart.isCartPageVisible(), "Cart page is visible");
	}
	
	@Test
	public void TC_DB_058_LogoRedirectsHome() {
	    String testCaseId = "TC_DB_058";
	    TestExecutionHelper.executeIfPriority(testCaseId);
	    HomePage home = new HomePage(driver);
	    home.clickLogo();
	    Assert.assertTrue(driver.getCurrentUrl().contains("demoblaze"), "Logo redirect to home page");
	}
}
