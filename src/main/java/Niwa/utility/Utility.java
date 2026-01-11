package Niwa.utility;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Utility {

	WebDriver driver;

	public Utility(WebDriver driver) {
		this.driver = driver;
	}

	public void waitForElementToAppear(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}

	public void waitForWebElementToAppear(WebElement findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(findBy));
	}

	public void waitForErrorMessageToAppear(WebElement findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(findBy));
	}

	public void waitAndClick(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(element)).click();

	}

	public void replaceText(WebElement element, String text) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(element));
		// waitForVisibility(element); // explicit wait
		element.click(); // ensure focus
		// Select all text
		element.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		// Delete selected text
		element.sendKeys(Keys.DELETE);
		// Type new text
		element.sendKeys(text);
		// Trigger blur / change event
		element.sendKeys(Keys.TAB);
	}

	public void waitForDropDownValue(WebElement dropdown, List<WebElement> options, String value) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		wait.until(ExpectedConditions.elementToBeClickable(dropdown));
		dropdown.click();

		wait.until(ExpectedConditions.visibilityOfAllElements(options));

		for (WebElement option : options) {
			if (option.getText().equalsIgnoreCase("O+")) {
				option.click();
				break;
			}
		}
	}

}
