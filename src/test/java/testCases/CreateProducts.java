package testCases;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

import genericUtility.ExcelUtility;
import genericUtility.PropertiesFileUtility;
import genericUtility.WebDriverUtility;
import genericUtility.javaUtility;
import objectRepository.CampaignPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.ProductPage;

public class CreateProducts {

	public static void main(String[] args) throws InterruptedException, Throwable {
		PropertiesFileUtility putil = new PropertiesFileUtility();
		ExcelUtility eutil = new ExcelUtility();
		javaUtility jutil= new javaUtility();
		WebDriverUtility wutil= new WebDriverUtility();
		
		String BROWSER = putil.toReadDataFromPropertiesFile("Browser");
		String URL = putil.toReadDataFromPropertiesFile("Url");
		String USERNAME = putil.toReadDataFromPropertiesFile("Username");
		String PASSWORD = putil.toReadDataFromPropertiesFile("Password");
	     
	     WebDriver driver=null;
	     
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
	     
	       driver.manage().window().maximize();
	       wutil.waitForPagetoLoad(driver);
	       driver.get(URL);
	       LoginPage lp= new LoginPage(driver);
	       lp.getUsernameTF().sendKeys(USERNAME);
           lp.getPasswordTF().sendKeys(PASSWORD);
           lp.getLoginBtn().click();
       
       String datereq = jutil.toGetRequiredData(30);

       
       String prodName = eutil.toReadDataFromExcelFile("Product", 1, 0);
  	   String productQuantity = eutil.toReadDataFromExcelFile("Product", 1, 1);
  	   String price = eutil.toReadDataFromExcelFile("Product", 1, 2);
       
	       
	       //automatically will add the product name bygiving bydefault number
	       Random ran= new Random();
	       int rand = ran.nextInt(100);
	       HomePage hp= new HomePage(driver);
	       ProductPage pp= new ProductPage(driver);
	       hp.getProduct().click();
	       pp.getProduct().click();
	       Thread.sleep(3000);
	       pp.getProductName().sendKeys(prodName+jutil.toGetRandomNo());
	       
	       //dropdown1
	       
	       WebElement category 	= pp.getProductCategory();
            wutil.select(category, "Furniture");      
	       pp.getpQuantity().sendKeys(productQuantity);
	       
	       pp.getPPrice().clear();
	       pp.getPPrice().sendKeys(price);
	       
	       
	     //dropdown2
	       WebElement vendor = pp.getVendorId();
	       wutil.select(vendor, 2);
	       
	       pp.getAddProduct().click();
	       
	       CampaignPage cp = new CampaignPage(driver); 
           cp.getCloseMsg().click();

	       
		      WebElement icon = hp.getUserIcon();
		      
		      wutil.mouseHoverOnWebElement(driver, icon);

	       
               hp.getLogout();
     
     
	          driver.quit();
	       
    
	}

}
