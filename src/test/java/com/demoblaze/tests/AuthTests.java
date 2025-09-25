package com.demoblaze.tests;

import com.demoblaze.pages.HomePage;
import com.demoblaze.pages.LoginModal;
import com.demoblaze.pages.SignUpModal;
import com.demoblaze.utils.BaseTest;
import com.demoblaze.utils.SyntheticDataGenerator;
import com.demoblaze.utils.TestExecutionHelper;
import com.demoblaze.utils.Waiter;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AuthTests extends BaseTest {

    @Test
    public void TC_DB_001_SignUpWithValidData() {
        String testCaseId = "TC_DB_001";
        TestExecutionHelper.executeIfPriority(testCaseId);
        HomePage home = new HomePage(driver);
        home.openSignUp();
        SignUpModal sign = new SignUpModal(driver);
        String username = SyntheticDataGenerator.randomUsername();
        String password = SyntheticDataGenerator.randomPassword();
        sign.enterUsername(username);
        sign.enterPassword(password);
        sign.submit();
        Waiter w = new Waiter(driver);
        Assert.assertTrue(w.alertPresent(5), "Expected sign up alert");
        String text = driver.switchTo().alert().getText();
        driver.switchTo().alert().accept();
        Assert.assertTrue(
            text.toLowerCase().contains("sign up") || text.toLowerCase().contains("success"),
            "Unexpected alert message: " + text
        );
    }

    @Test
    public void TC_DB_002_SignUpExistingUser() {
        String testCaseId = "TC_DB_002";
        TestExecutionHelper.executeIfPriority(testCaseId);
        HomePage home = new HomePage(driver);
        home.openSignUp();
        SignUpModal sign = new SignUpModal(driver);
        sign.enterUsername("Devstringx");
        sign.enterPassword("devstringx");
        sign.submit();
        Waiter w = new Waiter(driver);
        Assert.assertTrue(w.alertPresent(5), "Expected alert for existing user");
        String text = driver.switchTo().alert().getText();
        driver.switchTo().alert().accept();
        Assert.assertTrue(text.toLowerCase().contains("already"), "Unexpected alert message: " + text);
    }

    @Test
    public void TC_DB_003_LoginWithValidCredentials() {
        String testCaseId = "TC_DB_003";
        TestExecutionHelper.executeIfPriority(testCaseId);
        HomePage home = new HomePage(driver);
        home.openLogin();
        LoginModal login = new LoginModal(driver);
        String username = "Devstringx"; // can also be synthetic if test account created
        String password = "devstringx";
        login.enterUsername(username);
        login.enterPassword(password);
        login.submit();
        Assert.assertTrue(driver.findElements(org.openqa.selenium.By.id("nameofuser")).size() > 0, "Name is shown after login");
    }

    @Test
    public void TC_DB_004_LoginInvalid() {
        String testCaseId = "TC_DB_004";
        TestExecutionHelper.executeIfPriority(testCaseId);
        HomePage home = new HomePage(driver);
        home.openLogin();
        LoginModal login = new LoginModal(driver);
        String username = SyntheticDataGenerator.randomUsername();
        String password = SyntheticDataGenerator.randomPassword();
        login.enterUsername(username);
        login.enterPassword(password);
        login.submit();
        Waiter w = new Waiter(driver);
        Assert.assertTrue(w.alertPresent(5), "Expected alert on invalid login");
        String text = driver.switchTo().alert().getText();
        driver.switchTo().alert().accept();
        Assert.assertTrue(text.length() > 0);
    }
}
