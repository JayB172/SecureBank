package SeleniumProjects.BankApplication.tests;
import org.testng.Assert;
import org.testng.annotations.Test;
import SeleniumProjects.BankApplication.TestComponents.DriverSetup;

public class LoginTests extends DriverSetup {
	
	@Test
	public void TC_LOGIN_01(){
		loginPage.login("admin", "admin123");
		
	}
	
	@Test
	public void TC_LOGIN_02() {
		loginPage.login("wrong" , "wrong123");
		String error = loginPage.getErrorMessage();
		Assert.assertEquals(error, "⚠️ Invalid username or password. Please try again.");
	}
	
	@Test
	public void TC_LOGIN_03() {
		String visible = loginPage.passwordVisibilty("wrong", "wrong123");
		Assert.assertEquals(visible, "text");
	}
	

}
