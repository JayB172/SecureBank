package SeleniumProjects.BankApplication.utilitites;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AllWaits {
	
	WebDriver driver;
	WebDriverWait wait;
	
	public AllWaits(WebDriver driver) {
		this.driver = driver;
	}
	
	private WebDriverWait getWait(int a) {
		return new WebDriverWait(driver, Duration.ofSeconds(a));
	}
	
	public void WaitforWebElementToBeVisible(WebElement ele) {
		getWait(10).until(ExpectedConditions.visibilityOf(ele));
	}
	
	public void waitForElementToBeClickable(WebElement ele) {
		getWait(10).until(ExpectedConditions.elementToBeClickable(ele));
	}
	
	public void WaitforWebElementToBeInvisible(WebElement ele) {
		getWait(10).until(ExpectedConditions.invisibilityOf(ele));
	}

	public void waitForListOfWebElementToDisplay(List<WebElement> ele) {
		getWait(10).until(ExpectedConditions.visibilityOfAllElements(ele));
	}

}
