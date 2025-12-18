package testCases;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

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
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import genericUtility.ExcelUtility;
import genericUtility.PropertiesFileUtility;
import genericUtility.WebDriverUtility;
import genericUtility.javaUtility;
import objectRepository.CampaignPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;

public class CreateCampaignWithExpDate {

	public static void main(String[] args) throws Throwable {
		
		PropertiesFileUtility putil = new PropertiesFileUtility();
		ExcelUtility eutil = new ExcelUtility();
		javaUtility jutil= new javaUtility();
		WebDriverUtility wutil= new WebDriverUtility();
		
		String BROWSER = putil.toReadDataFromPropertiesFile("Browser");
		String URL = putil.toReadDataFromPropertiesFile("Url");
		String USERNAME = putil.toReadDataFromPropertiesFile("Username");
		String PASSWORD = putil.toReadDataFromPropertiesFile("Password");
		
		 String campname = eutil.toReadDataFromExcelFile("campaigns", 1, 2);
		  String targetSize = eutil.toReadDataFromExcelFile("campaigns", 1, 3);
	     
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
	       
	     //create Campaign 
       
       HomePage hp=new HomePage(driver);
       hp.getCreateCampBtn().click();
       CampaignPage cp = new CampaignPage(driver); 
       cp.getCampaignNameTF().sendKeys(campname+jutil.randomAlphabets());
	   cp.getCampaignStatus().sendKeys("successfull");
	       WebElement TSize = cp.getTargetSizeTF();
	      TSize.clear();
	      TSize.sendKeys(targetSize);
	      
	      WebElement expCloseDate = cp.getDateTF();
	      Actions act= new Actions(driver);
	      act.click(expCloseDate).sendKeys(datereq).perform();
	      
	     
	      cp.getCreateCampaignSubmitBtn().click();
	      
	      
	      //validation
	      WebElement toastMsg = cp.getToastMsg();
	      wutil.waitForVisibilityOfElement(driver, toastMsg);
	      String msg = toastMsg.getText();
	            
	      
	      
	      if (msg.contains(campname)) {
	    	  
	    	  System.out.println("Campaign Created");
			
		} else {
			
	    	  System.out.println("Campaign not Created");


		}
	      
	      cp.getCloseMsg().click();
	      
	      //logout action
	      
	      WebElement icon = hp.getUserIcon();
	      
	      wutil.mouseHoverOnWebElement(driver, icon);
	      
	     hp.getLogout();
	      
	      
	      driver.quit();
	      
	      
	      
	      
	      
	      
	}

	
	}


