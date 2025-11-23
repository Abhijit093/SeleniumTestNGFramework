package tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import Niwa.TestComponent.BaseTest;

public class loginTest extends BaseTest {

	@Test(priority = 1)
	public void loginPage() throws InterruptedException, IOException {

		Thread.sleep(3000);
		;

		/*
		 * login=LaunchApplication(); Thread.sleep(5000);
		 */
		login.loginToApplication("Admin", "admin123");
		Thread.sleep(5000);

		Assert.assertTrue(login.logoValidation(), "Logo is not displyed");

	}

	@Test(priority = 2)
	public void ErrorValidation() throws InterruptedException {

		login.loginToApplication("Admin", "admin");
		Assert.assertEquals("Invalid credentials", login.getErrorMessaage());
	}

	@Test(priority = 3)
	public void RequriedMessagevalidation() throws InterruptedException {
		login.clickLoginWithoutCredentials();
		Assert.assertEquals("Required", login.getRequiredMessgae());
	}
}
