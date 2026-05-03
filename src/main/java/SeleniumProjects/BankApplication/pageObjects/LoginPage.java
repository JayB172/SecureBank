package SeleniumProjects.BankApplication.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumProjects.BankApplication.utilitites.AllWaits;

public class LoginPage extends AllWaits {
	
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super (driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "username")
	WebElement userName;
	
	@FindBy(id = "password")
	WebElement Password;
	
	@FindBy(id = "login-btn")
	WebElement loginBtn;
	
	@FindBy(id = "alert-message")
	WebElement errorMessage;
	
	@FindBy(id="toggle-password")
	WebElement eyeBtn;
	
	public void launchApp() {
		driver.get("https://www.qaplayground.com/bank");
	}
	
	public void login(String user , String passwd) {
		userName.sendKeys(user);
		Password.sendKeys(passwd);
		loginBtn.click();
	}
	
	public String getErrorMessage() {
		WaitforWebElementToBeVisible(errorMessage);
		return errorMessage.getText();
	}
	
	public String passwordVisibilty(String user , String passwd) {
		userName.sendKeys(user);
		Password.sendKeys(passwd);
		eyeBtn.click();;
		String type = Password.getAttribute("type");
		return type;
	}
	

}
