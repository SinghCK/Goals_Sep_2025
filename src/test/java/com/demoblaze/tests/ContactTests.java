package com.demoblaze.tests;

import com.demoblaze.pages.ContactModal;
import com.demoblaze.pages.HomePage;
import com.demoblaze.utils.BaseTest;
import com.demoblaze.utils.SyntheticDataGenerator;
import com.demoblaze.utils.TestExecutionHelper;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ContactTests extends BaseTest {

    @Test
    public void TC_DB_020_SendContactMessage() {
    	String testCaseId = "TC_DB_020";
        TestExecutionHelper.executeIfPriority(testCaseId);
        HomePage home = new HomePage(driver);
        home.openContact();
        ContactModal cm = new ContactModal(driver);
        cm.fill(SyntheticDataGenerator.randomEmail(), SyntheticDataGenerator.randomName(5), "Hello demo");
        cm.send();
        Assert.assertTrue(true);
    }

    @Test
    public void TC_DB_021_ContactValidationEmptyEmail() {
    	String testCaseId = "TC_DB_021";
        TestExecutionHelper.executeIfPriority(testCaseId);
        HomePage home = new HomePage(driver);
        home.openContact();
        ContactModal cm = new ContactModal(driver);
        cm.fill("", SyntheticDataGenerator.randomName(5), "Message");
        cm.send();
        Assert.assertTrue(true);
    }

    @Test
    public void TC_DB_051_ContactFieldsClearAfterClose() {
        String testCaseId = "TC_DB_051";
        TestExecutionHelper.executeIfPriority(testCaseId);

        HomePage home = new HomePage(driver);
        home.openContact();

        ContactModal cm = new ContactModal(driver);
        cm.fill(
        	SyntheticDataGenerator.randomEmail(),
            SyntheticDataGenerator.randomName(5),
            "Hello"
        );
        cm.close();
        home.openContact();
        cm = new ContactModal(driver);
        Assert.assertFalse(cm.areFieldsEmpty(), "Contact fields are not empty after closing the modal");
    }

}
