package campainTest;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import BaseTest.BaseClass;
import genericUtility.ExcelUtility;
import genericUtility.PropertiesFileUtility;
import genericUtility.WebDriverUtility;
import genericUtility.javaUtility;
import objectRepository.CampaignPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;



@Listeners(listenerUtility.ListenerImplemntation.class)
public class CampaignTest extends BaseClass { 
	
	@Test(groups="regression")
	
	public void toCreateCampaignWithExpDateTest() throws Throwable {
		
		
	 ExcelUtility eutil = new ExcelUtility();
	 javaUtility jutil= new javaUtility();
	
	 String campname = eutil.toReadDataFromExcelFile("campaigns", 1, 2);
	 String targetSize = eutil.toReadDataFromExcelFile("campaigns", 1, 3);       
   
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
     
     Assert.assertTrue(msg.contains(campname));
            
      
      
//      if (msg.contains(campname)) {
//    	  
//    	  System.out.println("Campaign Created");
//		
//	} else {
//		
//    	  System.out.println("Campaign not Created");
//
//
//	}
      
      cp.getCloseMsg().click();
      
	}
      
      @Test(groups="regression")
      public void toCreateCampaignWithMandatoryFieldTest() throws Throwable
      {
    	  
  		ExcelUtility eutil = new ExcelUtility();
  		javaUtility jutil= new javaUtility();
  		
  		String campname = eutil.toReadDataFromExcelFile("campaigns", 1, 2);
  		String targetSize = eutil.toReadDataFromExcelFile("campaigns", 1, 3);
//   	   String status = eutil.toReadDataFromExcelFile("campaigns", 1, 4);

  	     
  	       
  	       
             
             //String datereq = jutil.toGetRequiredData(30);
      	   
  	     //create Campaign 
             
             HomePage hp=new HomePage(driver);
             hp.getCreateCampBtn().click();
             
             CampaignPage cp = new CampaignPage(driver);          
  	       cp.getCampaignNameTF().click();
  	      cp.getCampaignNameTF().sendKeys(campname+jutil.randomAlphabets());
//          cp.getCampaignStatus().sendKeys(status);
  	       WebElement TSize = cp.getTargetSizeTF();
  	      TSize.clear();
  	      Thread.sleep(2000);
  	      TSize.sendKeys(targetSize);
  	      
  	      cp.getCreateCampaignSubmitBtn().click();
  	      
  	      //validation
  	      WebElement toastMsg = cp.getToastMsg();
  	      wutil.waitForVisibilityOfElement(driver, toastMsg);
  	      String msg = toastMsg.getText();
	     Assert.assertTrue(msg.contains(campname));//can give assertfalse to fail the case

  	      
//  	      if (msg.contains(campname)) {
//  	    	  
//  	    	  System.out.println("Campaign Created");
//  			
//  		} else {
//  			
//  	    	  System.out.println("Campaign not Created");
//
//
//  		}
  	      
  	     cp.getCloseMsg().click();
  	           	       
  	}


@Test(groups="smoke")

       public void toCreateCampaignWithStatusTest() throws Throwable
       {

           ExcelUtility eutil = new ExcelUtility();
           javaUtility jutil= new javaUtility();

           String campname = eutil.toReadDataFromExcelFile("campaigns", 1, 2);
           String targetSize = eutil.toReadDataFromExcelFile("campaigns", 1, 3);
	       String status = eutil.toReadDataFromExcelFile("campaigns", 1, 4);

 
             
   
 String datereq = jutil.toGetRequiredData(30);


   
 //create Campaign
 HomePage hp=new HomePage(driver);
   hp.getCreateCampBtn().click();
   CampaignPage cp = new CampaignPage(driver);
   
   cp.getCampaignNameTF().sendKeys(campname+jutil.randomAlphabets());
   cp.getCampaignStatus().sendKeys(status);
   WebElement TSize = cp.getTargetSizeTF();
  TSize.clear();
  Thread.sleep(2000);
  TSize.sendKeys(targetSize);
  cp.getCreateCampaignSubmitBtn().click();
  
  
  //validation
  
  WebElement toastMsg = cp.getToastMsg();
  wutil.waitForVisibilityOfElement(driver, toastMsg);
  String msg = toastMsg.getText();
  Assert.assertTrue(msg.contains(campname));

  
//  if (msg.contains(campname)) {
//	  
//	  System.out.println("Campaign Created");
//	
//} else {
//	
//	  System.out.println("Campaign not Created");
//
//
//}
  
  cp.getCloseMsg().click();
  
   
}

}





  	

  


