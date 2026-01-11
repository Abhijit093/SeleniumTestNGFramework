package tests;

import org.testng.annotations.Test;

import Niwa.POM.adminPOM;
import Niwa.TestComponent.BaseTest;

public class AdminPageTest extends BaseTest {

	@Test
	public void adminPage() throws InterruptedException {

		login.loginToApplication("admin", "admin123");
		adminPOM admin = new adminPOM(driver);
		admin.Admin("Abhijit", "test");
	}
}
