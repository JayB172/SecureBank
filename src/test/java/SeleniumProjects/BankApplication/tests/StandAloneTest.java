package SeleniumProjects.BankApplication.tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class StandAloneTest {
	
	@Test
	public void standAlone() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.qaplayground.com/bank");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	

}
