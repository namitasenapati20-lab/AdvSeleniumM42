package BaseTest;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import genericUtility.PropertiesFileUtility;
import genericUtility.WebDriverUtility;
import objectRepository.HomePage;
import objectRepository.LoginPage;

public class BaseClass {
	
	public WebDriver driver=null;
	public static WebDriver sdriver=null;//listenerPurpose
	public PropertiesFileUtility putil = new PropertiesFileUtility();
	public WebDriverUtility wutil= new WebDriverUtility();


	
	@BeforeSuite(groups= {"smoke","regression"})
	  public void beforeSuite() {
		  Reporter.log("DB Open", true);

	  }
	
	//@org.testng.annotations.Parameters("BROWSER")
	@BeforeClass(groups= {"smoke","regression"})
	  public void beforeClass() throws Throwable {//pass string BROWSER in beforeclass method
		
		//String BROWSER = putil.toReadDataFromPropertiesFile("Browser");
		String BROWSER =System.getProperty("Browser");

	     if(BROWSER.equals("Chrome"))
	     {
	    	 ChromeOptions settings = new ChromeOptions(); 
	 		Map<String, Object> prefs = new HashMap<>(); 
	 		prefs.put("profile.password_manager_leak_detection", false); 
	 		settings.setExperimentalOption("prefs", prefs); 
	 	     driver=new ChromeDriver(settings); 
	     }
	     else if(BROWSER.equals("Edge"))
	     {
	    	 
	    	 driver = new EdgeDriver();
	     }
	     else if(BROWSER.equals("Firefox"))
	     {
	    	 
	    	 driver = new FirefoxDriver();
	     }	
	     
	     sdriver=driver;
	     Reporter.log("Launch Browser", true);

	  }
	
	@BeforeMethod(groups= {"smoke","regression"})
	  public void beforeMethod() throws Throwable {
		
		String URL = putil.toReadDataFromPropertiesFile("Url");
		String USRNAME = putil.toReadDataFromPropertiesFile("Username");
		String PASSWORD = putil.toReadDataFromPropertiesFile("Password");
		 
		   driver.manage().window().maximize();
		   wutil.waitForPagetoLoad(driver);
	       driver.get(URL);
	       LoginPage lp= new LoginPage(driver);
	       lp.getUsernameTF().sendKeys(USRNAME);
           lp.getPasswordTF().sendKeys(PASSWORD);
           lp.getLoginBtn().click();
           Reporter.log("login", true);
        
	  }

	  @AfterMethod(groups= {"smoke","regression"})
	  public void afterMethod() {
          HomePage hp=new HomePage(driver);
          WebElement icon = hp.getUserIcon();
	      wutil.mouseHoverOnWebElement(driver, icon);
	      hp.getLogout().click();
	      Reporter.log("logout", true);

	  }

	  

	  @AfterClass(groups= {"smoke","regression"})
	  public void afterClass() {
		  driver.quit();
	      Reporter.log("Close Browser", true);

	  }

	  

	  @AfterSuite(groups= {"smoke","regression"})
	  public void afterSuite() {
	      Reporter.log("DB Close", true);

	  }

	}


