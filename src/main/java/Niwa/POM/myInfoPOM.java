package Niwa.POM;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Niwa.utility.Utility;

public class myInfoPOM extends Utility {
	WebDriver driver;
	Utility util;

	public myInfoPOM(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		util = new Utility(driver);
	}

	@FindBy(xpath = "//span[text()='My Info']")
	private WebElement clickOnMyInfo;

	@FindBy(xpath = "//input[@name='firstName']")
	private WebElement passFirstName;

	@FindBy(xpath = "//input[@name ='middleName']")
	private WebElement middleName;

	@FindBy(xpath = "//input[@name='lastName']")
	private WebElement lastName;

	@FindBy(xpath = "(//div[@class='oxd-select-text oxd-select-text--active'])[3]")
	private WebElement bloodTypeDropdown;

	@FindBy(xpath = "//div[@role='listbox']")
	private List<WebElement> dropDownList;

	public void infoSave() throws InterruptedException {

		waitAndClick(clickOnMyInfo);
		// clickOnMyInfo.click();
		Thread.sleep(3000);
		replaceText(passFirstName, "Practice");
		replaceText(middleName, "Test");
		replaceText(lastName, "Sampel");
		Thread.sleep(5000);

	}

	public void changesSaved() throws InterruptedException {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,650)");
		Thread.sleep(3000);
	}

	public void handleBloodDropdown() throws InterruptedException {
		waitForDropDownValue(bloodTypeDropdown, dropDownList, "O+");
		Thread.sleep(5000);

	}

}
