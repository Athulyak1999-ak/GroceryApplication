package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;
import utilities.RandomDataUtility;
import pages.DeliveryBoyPage;

public class DeliveryBoyTest extends Base{
	HomePage home;
	DeliveryBoyPage dp;
	@Test
	public void verifyWhetherUserIsAbleToAddNewDeliveryBoy() throws IOException {
		String usernameValue=ExcelUtility.getStringData(0, 0, "LoginPage");
		String passwordValue=ExcelUtility.getStringData(0, 1, "LoginPage");
		LoginPage lp=new LoginPage(driver);
		lp.enterUsernameOnUsernameField(usernameValue).enterPasswordOnPasswordField(passwordValue);
		home=lp.clickLoginButton();
		//HomePage hp=new HomePage(driver);
		dp=home.clickDeliveryBoyMoreInfo();
		//DeliveryBoyPage dp = new DeliveryBoyPage(driver);
		dp.clickAddNewDeliveryBoy();
		RandomDataUtility rdu=new RandomDataUtility();
		String deliveryBoynameValue=rdu.generateRandomFullname();
		String deliveryBoyEmailValue=rdu.generateRandomEmailid();
		String deliveryBoyPhoneValue=rdu.generateRandomPhoneNumber();
		String deliveryBoyAddressValue=rdu.generateRandomAddress();
		String deliveryBoyUsernameValue=rdu.generateRandomUserName();
		String deliveryBoyPasswordValue=rdu.generateRandomPassword();
		dp.enterDeliveryBoyNameOnDeliveryBoyNameField(deliveryBoynameValue).enterDeliveryBoyEmailOnDeliveryBoyEmailField(deliveryBoyEmailValue).enterDeliveryBoyPhoneOnDeliveryBoyPhoneField(deliveryBoyPhoneValue).enterDeliveryBoyAddressOnDeliveryBoyAddressField(deliveryBoyAddressValue).enterDeliveryBoyUsernameOnDeliveryBoyUsernameField(deliveryBoyUsernameValue).enterDeliveryBoyPasswordOnDeliveryBoyPasswordField(deliveryBoyPasswordValue).scrollPage().clickSaveButton();

		String actual=dp.verifyAddDeliveryBoyalertIsdisplayed();
		String expected="×\nAlert!\nDelivery Boy Details Created Successfully";
		Assert.assertEquals(actual, expected, Constant.USERABLETOADDDELIVERY);
		
	}

}
