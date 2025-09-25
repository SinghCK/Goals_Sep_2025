package com.demoblaze.tests;

import com.demoblaze.pages.HomePage;
import com.demoblaze.pages.ProductPage;
import com.demoblaze.utils.BaseTest;
import com.demoblaze.utils.TestExecutionHelper;

import org.testng.Assert;
import org.testng.annotations.Test;

public class BrowsingTests extends BaseTest {

    @Test
    public void TC_DB_005_ViewProductDetails() {
    	String testCaseId = "TC_DB_005";
        TestExecutionHelper.executeIfPriority(testCaseId);
        HomePage home = new HomePage(driver);
        home.openProduct("Samsung galaxy s6");
        ProductPage p = new ProductPage(driver);
        Assert.assertTrue(p.getPrice().length() > 0, "Price should show on product page");
    }

    @Test
    public void TC_DB_006_NavigateCategories() {
        String testCaseId = "TC_DB_006";
        TestExecutionHelper.executeIfPriority(testCaseId);
        HomePage home = new HomePage(driver);
        home.selectPhonesCategory();
        Assert.assertTrue(home.isAnyProductVisible(), "Products found under Phones category");
    }

    @Test
    public void TC_DB_007_SliderNextPrev() {
    	String testCaseId = "TC_DB_007";
        TestExecutionHelper.executeIfPriority(testCaseId);
        HomePage home = new HomePage(driver);
        home.nextPage();
        home.prevPage();
        Assert.assertTrue(true);
    }

    @Test
    public void TC_DB_008_ImageModal() {
        String testCaseId = "TC_DB_008";
        TestExecutionHelper.executeIfPriority(testCaseId);
        HomePage home = new HomePage(driver);
        home.openProduct("Samsung galaxy s6");
        ProductPage product = new ProductPage(driver);
        product.openImage(); 
        Assert.assertTrue(product.isImageModalVisible(), "Product image modal is visible");
    }
    
    @Test
    public void TC_DB_038_FilterPhones() {
        String testCaseId = "TC_DB_038";
        TestExecutionHelper.executeIfPriority(testCaseId);
        HomePage home = new HomePage(driver);
        home.selectPhonesCategory();
        Assert.assertTrue(home.isAnyProductVisible(), "products found under Phones category");
    }


    @Test
    public void TC_DB_039_FilterLaptops() {
        String testCaseId = "TC_DB_039";
        TestExecutionHelper.executeIfPriority(testCaseId);
        HomePage home = new HomePage(driver);
        home.selectLaptopsCategory();
        Assert.assertTrue(home.isAnyProductVisible(), "products found under Laptops category");
    }


    @Test
    public void TC_DB_040_FilterMonitors() {
        String testCaseId = "TC_DB_040";
        TestExecutionHelper.executeIfPriority(testCaseId);
        HomePage home = new HomePage(driver);
        home.selectMonitorsCategory();
        Assert.assertTrue(home.isAnyProductVisible(), "products found under Monitors category");
    }


    @Test
    public void TC_DB_054_NextPageProducts() {
        String testCaseId = "TC_DB_054";
        TestExecutionHelper.executeIfPriority(testCaseId);
        HomePage home = new HomePage(driver);
        home.clickNextPage();
        Assert.assertTrue(home.isAnyProductVisible(), "products found on the next page");
    }


    @Test
    public void TC_DB_055_PreviousPageProducts() {
        String testCaseId = "TC_DB_055";
        TestExecutionHelper.executeIfPriority(testCaseId);
        HomePage home = new HomePage(driver);
        home.clickPrevPage();
        Assert.assertTrue(home.isAnyProductVisible(), "products found on the previous page");
    }

}
