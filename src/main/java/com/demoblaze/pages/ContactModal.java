package com.demoblaze.pages;

import com.demoblaze.utils.Waiter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.Arrays;
import java.util.List;

public class ContactModal {
	private final WebDriver driver;
	private final Waiter waiter;

	public ContactModal(WebDriver driver) {
		this.driver = driver;
		this.waiter = new Waiter(driver);
	}

	private final List<By> emailLocators = Arrays.asList(By.id("recipient-email"),
			By.xpath("//label[contains(text(),'Email')]/following-sibling::input"));

	private final List<By> nameLocators = Arrays.asList(By.id("recipient-name"),
			By.xpath("//label[contains(text(),'Name')]/following-sibling::input"));

	private final List<By> messageLocators = Arrays.asList(By.id("message-text"),
			By.xpath("//label[contains(text(),'Message')]/following-sibling::textarea"));

	private final List<By> sendLocators = Arrays.asList(By.xpath("//button[text()='Send message']"),
			By.cssSelector("button[onClick*='send']"));
	
	private final List<By> closeLocators = Arrays.asList(
            By.xpath("//button[text()='Close']"),
            By.cssSelector("button[data-dismiss='modal']")
    );

	public void fill(String e, String n, String m) {
		WebElement element;
		element = waiter.visibleFromList(emailLocators);
		element.sendKeys(e);
		element = waiter.visibleFromList(nameLocators);
		element.sendKeys(n);
		element = waiter.visibleFromList(messageLocators);
		element.sendKeys(m);
	}

	public void send() {
		WebElement element = waiter.clickableFromList(sendLocators);
		element.click();
	}

	public boolean areFieldsEmpty() {
		WebElement emailElement = waiter.visibleFromList(emailLocators);
		WebElement nameElement = waiter.visibleFromList(nameLocators);
		WebElement messageElement = waiter.visibleFromList(messageLocators);

		return emailElement.getAttribute("value").isEmpty() && nameElement.getAttribute("value").isEmpty()
				&& messageElement.getAttribute("value").isEmpty();
	}
	
	public void close() {
	    waiter.clickableFromList(closeLocators).click();
	}


}
