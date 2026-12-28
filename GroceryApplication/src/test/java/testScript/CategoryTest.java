package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import pages.CategoryPage;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;

public class CategoryTest extends Base{
	HomePage home;
	CategoryPage cp;
	@Test
	public void verifyWhetherUserIsAbleToAddNewCategory() throws IOException {
		String usernameValue=ExcelUtility.getStringData(0, 0, "LoginPage");
		String passwordValue=ExcelUtility.getStringData(0, 1, "LoginPage");
		LoginPage lp=new LoginPage(driver);
		lp.enterUsernameOnUsernameField(usernameValue).enterPasswordOnPasswordField(passwordValue);
		home=lp.clickLoginButton();
		//HomePage hp=new HomePage(driver);
		cp=home.clickCategoryMoreInfo();
		//CategoryPage cp=new CategoryPage(driver);
		cp.addNewCategoryrButton();
		String categoryNameValue=ExcelUtility.getStringData(0, 0, "CategoryPage");
		cp.enterCategorNameOnCategorNameField(categoryNameValue).selectGroupName().selectFile().scrollPage().clickSaveButton();
	
		String actual=cp.categoryAddAlertIsDisplayed();
		String expected="×\nAlert!\nCategory Created Successfully";
		Assert.assertEquals(actual, expected, Constant.USERABLETOADDCATEGORY );
		
	}
	
	@Test
	public void verifyWhetherUserIsAbleToSearchTheNewlyAddedCategory() throws IOException {
		String usernameValue=ExcelUtility.getStringData(0, 0, "LoginPage");
		String passwordValue=ExcelUtility.getStringData(0, 1, "LoginPage");
		LoginPage lp=new LoginPage(driver);
		lp.enterUsernameOnUsernameField(usernameValue).enterPasswordOnPasswordField(passwordValue);
		home=lp.clickLoginButton();
		//HomePage hp=new HomePage(driver);
		cp=home.clickCategoryMoreInfo();
		//CategoryPage cp=new CategoryPage(driver);
		cp.clickSearchButton();
		String CategoryNameSearchValue=ExcelUtility.getStringData(2, 0, "CategoryPage");
		cp.enterCategoryNameOnCategoryNameSearchField(CategoryNameSearchValue).clickCategoryFinalSearch();
		
		String actual=cp.verifyWhetherCategoryIsDisplayed();
		String expected="Search List Categories";
		Assert.assertEquals(actual, expected, Constant.USERABLETOSEARCHCATEGORY);
		
		
	}
}
