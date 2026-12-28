package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CategoryPage {
	 public WebDriver driver;
	 public CategoryPage(WebDriver driver) {
		 this.driver=driver;
		 PageFactory.initElements(driver, this);
	 }
	 @FindBy(xpath="//a[@class='btn btn-rounded btn-danger']")WebElement addNewCategory;
	 @FindBy(xpath="//input[@id='category']") WebElement categoryName;
	 @FindBy(xpath="//li[@id='10-selectable']") WebElement selectGroupsName;
	 @FindBy(xpath="//input[@id='main_img']")WebElement fileUpload;
	@FindBy(xpath="//button[@type='submit']")WebElement saveCategory;
	 @FindBy(xpath="//div[@class='alert alert-success alert-dismissible']")WebElement sucessText;
	 @FindBy(xpath="//a[@class='btn btn-rounded btn-primary']")WebElement search;
	 @FindBy(xpath="//input[@class='form-control']")WebElement categoryNameSearch;
	 @FindBy(xpath="//button[@class='btn btn-danger btn-fix']")WebElement categoryFinalSearch;
	 @FindBy(xpath="//h4[text()='Search List Categories']")WebElement categorySearchAssertion;
	 
	 public CategoryPage addNewCategoryrButton() {
		 addNewCategory.click();
		 return this;
	 } 
	public CategoryPage enterCategorNameOnCategorNameField(String categoryNameValue) {
			categoryName.sendKeys(categoryNameValue);
			return this;
				
			
	}
	public CategoryPage selectGroupName() {
		selectGroupsName.click();
		return this;
		
	}
	public CategoryPage selectFile() {
		fileUpload.sendKeys("C:\\Users\\VICTUS\\Downloads\\fish.jpg");
		return this;
	}
	public CategoryPage scrollPage() {
		 JavascriptExecutor js = (JavascriptExecutor)driver;
		 js.executeScript("window.scrollBy(0,1000)","");
		 return this;
		 
	}
	public CategoryPage clickSaveButton() {
		//System.out.println("hello");
		Actions action=new Actions(driver);
		action.click(saveCategory).perform();
		//saveCategory.click(); 
		//System.out.println("hello111");
		return this;
	}
	public CategoryPage clickSearchButton() {
		
		search.click(); 
		return this;
	
	}
	public CategoryPage enterCategoryNameOnCategoryNameSearchField(String CategoryNameSearchValue) {
		categoryNameSearch.sendKeys(CategoryNameSearchValue);
		 return this;
	 }
	 public CategoryPage clickCategoryFinalSearch() {
		 categoryFinalSearch.click();
		 return this;
	 }
	
	 public String verifyWhetherCategoryIsDisplayed() {
		System.out.println(categorySearchAssertion.getText());
			return categorySearchAssertion.getText();
			
		}
	 public String categoryAddAlertIsDisplayed() {
		 System.out.println(sucessText.getText());
		 return sucessText.getText();
	 }
}
