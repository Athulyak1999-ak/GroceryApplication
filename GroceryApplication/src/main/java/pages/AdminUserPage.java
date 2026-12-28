package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AdminUserPage {
 public WebDriver driver;
 public AdminUserPage(WebDriver driver) {
	 this.driver=driver;
	 PageFactory.initElements(driver, this);
 }
 @FindBy(xpath="//a[@class='btn btn-rounded btn-danger']")WebElement AddNewAdmin;
 @FindBy(xpath="//input[@id='username']") WebElement adminUsername;
 @FindBy(xpath="//input[@id='password']")WebElement adminPassword;
 @FindBy(xpath="//select[@id='user_type']")WebElement dropdownUserType;
 @FindBy(xpath="//button[@class='btn btn-block-sm btn-danger' and @name='Create'] ")WebElement adminUserSave;
 @FindBy(xpath="//h1[text()='Admin Users']")WebElement adminUsersAssertion ;
 @FindBy(xpath="//a[@class='btn btn-rounded btn-primary']")WebElement adminsearch;
 @FindBy(xpath="//input[@id='un']")WebElement adminUserSearchUsername;
 @FindBy(xpath="//select[@id='ut']")WebElement dropdownSerachUserType;
 @FindBy(xpath="//button[@class='btn btn-block-sm btn-danger' and @value=\"sr\"]")WebElement adminUserFinalSearch;
 
 
 public AdminUserPage addNewAdminUserButton() {
	 AddNewAdmin.click();
	 return this;
 }
 public AdminUserPage enterAdminUsernameOnAdminUsernameField(String adminUsernameValue) {
	 adminUsername.sendKeys(adminUsernameValue);
	 return this;
	 
 }
 public AdminUserPage enterAdminPasswordOnAdminPasswordField(String adminPasswordValue) {
	 adminPassword.sendKeys(adminPasswordValue);
	 return this;
	 
 }
 public AdminUserPage clickDropDownUserType() {
	 dropdownUserType.click();
	 Select sl=new Select(dropdownUserType);
	 sl.selectByVisibleText("Admin");
	 return this;
	 
	 
 }
 public AdminUserPage saveAdminUser() {
	 adminUserSave.click();
	 return  this;
 }
 public boolean verifyWhetheradminUsersIsDisplayed() {
		return adminUsersAssertion.isDisplayed();
	}
 public AdminUserPage clickAdminSearchButton() {
	 adminsearch.click();
	 return this;
 }
 public AdminUserPage enterAdminUsernameOnAdminUsernameSearchField(String adminUserSearchUsernameValue) {
	 adminUserSearchUsername.sendKeys(adminUserSearchUsernameValue);
	 return this;
 }
 public AdminUserPage clickDropDownSearchUserType() {
	 dropdownSerachUserType.click();
	 Select sl=new Select(dropdownSerachUserType);
	 sl.selectByVisibleText("Admin");
	 return this;
	 
 }
 public AdminUserPage clickAdminUserFinalSearch() {
	 adminUserFinalSearch.click();
	 return this;
 }
}

