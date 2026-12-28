package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import constant.Constant;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;

public class LoginTest extends Base {
	HomePage home;
@Test(priority=1,description="user is try to login with valid username and vaild password",groups= {"smoke"})
 public void verifyUserLoginWithValidCredentials() throws IOException {
	String usernameValue=ExcelUtility.getStringData(0, 0, "LoginPage");
	String passwordValue=ExcelUtility.getStringData(0, 1, "LoginPage");
	LoginPage lp=new LoginPage(driver);
	lp.enterUsernameOnUsernameField(usernameValue).enterPasswordOnPasswordField(passwordValue);
	home=lp.clickLoginButton();
	boolean dashboardValue = lp.verifyWhetherDashboardIsDisplayed();
	Assert.assertTrue(dashboardValue, Constant.VALIDCREDENTIALERROR);
	 
 }
@Test(priority=2,description="user is try to login with invalid username and invaild password",retryAnalyzer=retry.Retry.class)
public void verifyUserLoginWithInValidCredentials() throws IOException {

	String usernameValue=ExcelUtility.getStringData(1, 0, "LoginPage");
	String passwordValue=ExcelUtility.getStringData(1, 1, "LoginPage");
	LoginPage lp=new LoginPage(driver);
	lp.enterUsernameOnUsernameField(usernameValue).enterPasswordOnPasswordField(passwordValue).clickLoginButton();
	String Actual = lp.verifyWhetherLoginPageTextIsDisplayed();
	String Expected="7rmart supermarket";
	Assert.assertEquals(Actual,Expected, Constant.INVALIDCREDENTIALERROR);
	
}
@Test(priority=3,description="user is try to login with valid username and invaild password")
public void verifyUserLoginWithValidUsernameAndInvalidPassword() throws IOException {

	String usernameValue=ExcelUtility.getStringData(2, 0, "LoginPage");
	String passwordValue=ExcelUtility.getStringData(2, 1, "LoginPage");
	LoginPage lp=new LoginPage(driver);
	lp.enterUsernameOnUsernameField(usernameValue).enterPasswordOnPasswordField(passwordValue).clickLoginButton();
	String Actual = lp.verifyWhetherLoginPageTextIsDisplayed();
	String Expected="7rmart supermarket";
	Assert.assertEquals(Actual,Expected, Constant.VAILDUSERNAMEANDINVAILDPASSWORD);
	
}
@Test(priority=4,description="user is try to login with invalid username and vaild password",groups= {"smoke"},dataProvider="loginData")
public void verifyUserLoginWithInValidUsernameAndValidPassword(String usernameValue, String passwordValue ) throws IOException {

//	String usernameValue=ExcelUtility.getStringData(3, 0, "LoginPage");
//	String passwordValue=ExcelUtility.getStringData(3, 1, "LoginPage");
	LoginPage lp=new LoginPage(driver);
	lp.enterUsernameOnUsernameField(usernameValue).enterPasswordOnPasswordField(passwordValue).clickLoginButton();
	String Actual = lp.verifyWhetherLoginPageTextIsDisplayed();
	String Expected="7rmart supermarket";
	Assert.assertEquals(Actual,Expected, Constant.INVAILDUSERNAMEANDVAILDPASSWORD);
	
}

@DataProvider(name = "loginData")
public Object[][] getDataFormDataProvider() {
	return new Object[][] { new Object[] { "Admin", "Admin1" }, new Object[] { "Admin1", "Admin2" },

	};

}
}
