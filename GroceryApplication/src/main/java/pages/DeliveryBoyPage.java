package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DeliveryBoyPage {
	public WebDriver driver;
	public DeliveryBoyPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
@FindBy(xpath="//a[@class='btn btn-rounded btn-danger']")WebElement addNewDeliveryBoy;
@FindBy(xpath="//input[@id='name']")WebElement name;
@FindBy(xpath="//input[@id='email']")WebElement email;
@FindBy(xpath="//input[@id='phone']")WebElement phone;
@FindBy(xpath="//textarea[@id='address']") WebElement address;
@FindBy(xpath="//input[@id='username']")WebElement username;
@FindBy(xpath="//input[@id='password']") WebElement password;
@FindBy(xpath="//button[@class='btn btn-danger']")WebElement save;
@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']")WebElement sucessText;

public DeliveryBoyPage clickAddNewDeliveryBoy() {
	addNewDeliveryBoy.click();
	return this;
}
public DeliveryBoyPage enterDeliveryBoyNameOnDeliveryBoyNameField(String nameValue) {
	name.sendKeys(nameValue);
	return this;
	 
}
public DeliveryBoyPage enterDeliveryBoyEmailOnDeliveryBoyEmailField(String emailValue) {
	email.sendKeys(emailValue);
	return this;
	 
}
public DeliveryBoyPage enterDeliveryBoyPhoneOnDeliveryBoyPhoneField(String phoneValue) {
	phone.sendKeys(phoneValue);
	 return this;
}
public DeliveryBoyPage enterDeliveryBoyAddressOnDeliveryBoyAddressField(String addressValue) {
	address.sendKeys(addressValue);
	return this;
	 
}
public DeliveryBoyPage enterDeliveryBoyUsernameOnDeliveryBoyUsernameField(String usernameValue) {
	username.sendKeys(usernameValue);
	return this;
	 
}
public DeliveryBoyPage enterDeliveryBoyPasswordOnDeliveryBoyPasswordField(String passwordValue) {
	password.sendKeys(passwordValue);
	return this;
	 
}
public DeliveryBoyPage clickSaveButton() {
	save.click(); 
	return this;
}
public DeliveryBoyPage scrollPage() {
	 JavascriptExecutor js = (JavascriptExecutor)driver;
	 js.executeScript("window.scrollBy(0,1000)","");
	 return this;
	 
}
public String verifyAddDeliveryBoyalertIsdisplayed() {
//	System.out.println(sucessText.getText());
	return sucessText.getText();
	
}
}
