package SeleniumProjects.BankApplication.TestComponents;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import SeleniumProjects.BankApplication.pageObjects.LoginPage;

public class DriverSetup {
	
	protected WebDriver driver ;
	protected LoginPage loginPage;
	
	protected WebDriver initializeDriver() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		return driver;
	}
	
	@BeforeMethod
	public void launchApplication() {
		driver = initializeDriver();
		loginPage = new LoginPage(driver);
		loginPage.launchApp();
	}
	
	@AfterMethod
	public void tearDown() {
		System.out.println("test completd");
		driver.close();
	} 

}
