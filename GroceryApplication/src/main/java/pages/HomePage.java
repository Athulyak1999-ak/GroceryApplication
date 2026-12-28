package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
 public WebDriver driver;
 
  public HomePage(WebDriver driver) {
	 this.driver=driver;
	 PageFactory.initElements(driver, this);
 }
 
 @FindBy(xpath="//a[@data-toggle='dropdown']")WebElement admin;
 @FindBy(xpath="//i[@class='ace-icon fa fa-power-off']")WebElement logout;
 @FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-admin' and @class='small-box-footer']") WebElement adminUserMoreInfo;
 @FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-deliveryboy' and  @class='small-box-footer']")WebElement deliveryBoyMoreInfo;
@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-category' and @class='small-box-footer']")WebElement categoryMoreInfo;
 public HomePage clickAdminButton() {
	//System.out.println("Admin");
	 admin.click();
	 return this;
 }
 public LoginPage clickLogoutButton() {
	 logout.click();
	 return new LoginPage(driver);
 }
 public AdminUserPage clickAdminUserMoreInfo() {
	 adminUserMoreInfo.click();
	 return new AdminUserPage(driver);
 }
 public DeliveryBoyPage clickDeliveryBoyMoreInfo() {
	 deliveryBoyMoreInfo.click();
	 return new DeliveryBoyPage(driver);
 }
 public CategoryPage clickCategoryMoreInfo() {
	 categoryMoreInfo.click();
	 return new CategoryPage(driver);
 }
}
