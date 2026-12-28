package testScript;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import constant.Constant;
import utilities.ScreenShortUtility;

public class Base {
	public WebDriver driver;
	Properties prop;
	FileInputStream fis;
	@BeforeMethod(alwaysRun=true)
	@Parameters("browsers")
	public void browserInitialization (String browsers) throws IOException  {
		prop=new Properties();
		fis= new FileInputStream(Constant.CONFIGFILE);
		prop.load(fis);
		if(browsers.equalsIgnoreCase("chrome")) {
			 driver =new ChromeDriver();
		}
		else if(browsers.equalsIgnoreCase("firefox")) {
			driver =new FirefoxDriver();
		}
		else if(browsers.equalsIgnoreCase("edge")) {
			driver =new EdgeDriver();
		}
	   
//		driver.get("https://groceryapp.uniqassosiates.com/admin/login");
		//propert and fileinputstream are the two classes used for reading url from the property file.
		driver.get(prop.getProperty("url"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));//implicitlyWait driver still work and check every .5 seconds to the url is load or not. 
		//if compltely load igonre the another complete wait time

		
	}
@AfterMethod(alwaysRun=true)

	public void closeBrowser(ITestResult itestresult) throws IOException
	{
	if(itestresult.getStatus()==ITestResult.FAILURE)
	{
	ScreenShortUtility screenshotutility=new ScreenShortUtility();
	screenshotutility.getScreenshot(driver, itestresult.getName());
	}
	// driver.close();
	//driver.quit();
	
	}
}



//ITestResult is an interface used for manage the life cycle of a testcase(pass or fail)
