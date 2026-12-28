package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;

public class HomeTest  extends Base{
	HomePage home;
	@Test
	public void verifyWhetherUserIsAbleToSuccessfullyLogout() throws IOException {
		String usernameValue=ExcelUtility.getStringData(0, 0, "LoginPage");
		String passwordValue=ExcelUtility.getStringData(0, 1, "LoginPage");
		LoginPage lp=new LoginPage(driver);
		lp.enterUsernameOnUsernameField(usernameValue).enterPasswordOnPasswordField(passwordValue);
		home=lp.clickLoginButton();
		//HomePage hp=new HomePage(driver);
		home.clickAdminButton();
		lp=home.clickLogoutButton();
		String Actual = lp.verifyWhetherLoginPageTextIsDisplayed();
		String Expected="7rmart supermarket";
		Assert.assertEquals(Actual,Expected, Constant.USERABLETOLOGOUT);
	}
	
	

}
