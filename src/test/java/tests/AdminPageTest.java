package tests;

import org.testng.annotations.Test;

import Niwa.POM.adminPOM;
import Niwa.TestComponent.BaseTest;

public class AdminPageTest extends BaseTest {

	@Test(dependsOnMethods = "loginPage")
	public void adminPage() throws InterruptedException {
		adminPOM admin = new adminPOM(driver);
		admin.Admin("Abhi09", "Abhijit");

	}
}
