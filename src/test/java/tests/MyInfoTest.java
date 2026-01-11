package tests;

import org.testng.annotations.Test;

import Niwa.POM.myInfoPOM;
import Niwa.TestComponent.BaseTest;

public class MyInfoTest extends BaseTest {

	@Test
	public void savePersonlDetail() throws InterruptedException {
		login.loginToApplication("admin", "admin123");
		myInfoPOM myInfo = new myInfoPOM(driver);
		myInfo.infoSave();
		myInfo.changesSaved();
		myInfo.handleBloodDropdown();
	}

}
