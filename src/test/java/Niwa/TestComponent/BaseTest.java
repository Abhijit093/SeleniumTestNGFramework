package Niwa.TestComponent;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import Niwa.POM.LoginPOM;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

    public WebDriver driver;
    public LoginPOM login;
    
    public WebDriver setUp() throws IOException {
    	
    	
    	Properties prop= new Properties();
    	FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"//src//main//java//Niwa//resources//GlobalData.properties");
    	prop.load(fis);
    	String browserName=prop.getProperty("browser");
    	
    	

        if (browserName.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();

        } else if (browserName.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();

        } else if (browserName.equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();

        }
        driver.manage().deleteAllCookies();
        driver.manage().window().maximize();
        return driver;
          
    }
    
    
    @BeforeMethod()
    public LoginPOM LaunchApplication() throws IOException {
    	driver= setUp();
    	login = new LoginPOM(driver);
    	login.goTo();
		return login;
    }
    


    @AfterMethod     
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
