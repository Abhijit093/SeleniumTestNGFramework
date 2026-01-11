package Niwa.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Niwa.utility.Utility;

public class LoginPOM extends Utility {

	WebDriver driver;

	public LoginPOM(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@name='username']")
	private WebElement username;

	@FindBy(xpath = "//input[@name='password']")
	private WebElement password;

	@FindBy(xpath = "//button[contains(@class,'oxd-button')]")
	private WebElement submitButton;

	@FindBy(xpath = "//div[@class='oxd-sidepanel-body']")
	private WebElement titleValdation;

	@FindBy(xpath = "//div[contains(@class,'oxd-alert-content')]")
	private WebElement InvalidErrorMessage;

	@FindBy(xpath = "(//form[@class='oxd-form']/descendant::div[contains(@class,'oxd-input-group oxd-input-field-bottom-space')])[1]/child::span")
	private WebElement RequiredMessage;

	public void loginToApplication(String Username, String Password) throws InterruptedException {
		Thread.sleep(5000);
		username.sendKeys(Username);
		password.sendKeys(Password);
		submitButton.click();
	}

	public boolean logoValidation() {
		return titleValdation.isDisplayed();
	}

	public void clickLoginWithoutCredentials() throws InterruptedException {
		Thread.sleep(5000);
		submitButton.click();
	}

	public String getErrorMessaage() {
		waitForWebElementToAppear(InvalidErrorMessage);
		return InvalidErrorMessage.getText();

	}

	public String getRequiredMessgae() {
		waitForErrorMessageToAppear(RequiredMessage);
		return RequiredMessage.getText();
	}

	public void goTo() {
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}

}
