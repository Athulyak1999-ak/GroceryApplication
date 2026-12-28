package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import pages.AdminUserPage;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;
import utilities.RandomDataUtility;

public class AdminUserTest  extends Base{
	HomePage home;
	AdminUserPage ap;
	@Test
	public void verifyWhetherUserIsAbleToAddNewAdminUser() throws IOException {
		String usernameValue=ExcelUtility.getStringData(0, 0, "LoginPage");
		String passwordValue=ExcelUtility.getStringData(0, 1, "LoginPage");
		LoginPage lp=new LoginPage(driver);
		lp.enterUsernameOnUsernameField(usernameValue).enterPasswordOnPasswordField(passwordValue);
		home=lp.clickLoginButton();
		//HomePage hp=new HomePage(driver);
		ap=home.clickAdminUserMoreInfo();
		//AdminUserPage ap= new AdminUserPage(driver);
		ap.addNewAdminUserButton();
		RandomDataUtility rdu=new RandomDataUtility();
		String adminUsernameValue=rdu.generateRandomUserName();
		String adminPasswordValue=rdu.generateRandomPassword();
		ap.enterAdminUsernameOnAdminUsernameField(adminUsernameValue).enterAdminPasswordOnAdminPasswordField(adminPasswordValue).clickDropDownUserType().saveAdminUser();
		boolean adminUsersValue = ap.verifyWhetheradminUsersIsDisplayed();
		Assert.assertTrue(adminUsersValue, Constant.USERABLETOADDADMINUSERS);
		
	}
	@Test
	public void verifyWhetherUserIsAbleToSearchTheNewlyAddedAdminUser() throws IOException {
		String usernameValue=ExcelUtility.getStringData(0, 0, "LoginPage");
		String passwordValue=ExcelUtility.getStringData(0, 1, "LoginPage");
		LoginPage lp=new LoginPage(driver);
		lp.enterUsernameOnUsernameField(usernameValue).enterPasswordOnPasswordField(passwordValue);
		home=lp.clickLoginButton();
		//HomePage hp=new HomePage(driver);
		ap=home.clickAdminUserMoreInfo();
		//AdminUserPage ap= new AdminUserPage(driver);
		ap.clickAdminSearchButton();
		String adminUserSearchUsernameValue=ExcelUtility.getStringData(0, 0, "AdminUsers");
		ap.enterAdminUsernameOnAdminUsernameSearchField(adminUserSearchUsernameValue).clickDropDownSearchUserType().clickAdminUserFinalSearch();
		boolean adminUsersValue = ap.verifyWhetheradminUsersIsDisplayed();
		Assert.assertTrue(adminUsersValue,Constant.USERABLETOSEARCHADMINUSERS);
	}

}
