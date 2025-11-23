package Niwa.POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Niwa.utility.Utility;

public class adminPOM extends Utility{
	
	WebDriver driver;
	Utility util;
	public adminPOM(WebDriver driver){
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		util = new Utility(driver);
	}
	
	
	
	@FindBy(xpath="//span[text()='Admin']")
	private WebElement clickOnAdmin;
	
	@FindBy(xpath="//div[@class='oxd-form-row']/descendant::input[@class='oxd-input oxd-input--active']")
	private WebElement passUsername;
	
	@FindBy(xpath="(//div[@class='oxd-select-wrapper'])[1]")
	private WebElement userRole;
	
	@FindBy(xpath="(//div[text()='Admin'])[1]")
	private WebElement userRoleDropdown;
	
	

	
	By nameOfEmployee=By.xpath("//div[contains(@class,'oxd-autocomplete-text-input oxd')]");
	
	public void Admin(String username, String Ename) throws InterruptedException {
		Thread.sleep(5000);
		clickOnAdmin.click();
		Thread.sleep(5000);
		passUsername.sendKeys(username);
		Thread.sleep(5000);
		userRole.click();
		userRoleDropdown.click();
		Thread.sleep(5000);
		util.waitForElementToAppear(nameOfEmployee);
		 WebElement element = driver.findElement(nameOfEmployee);
		    element.clear();
		    element.sendKeys(Ename);
		Thread.sleep(5000);
		
		
	}

	
	
	
	
	
	
	
	
	

}
