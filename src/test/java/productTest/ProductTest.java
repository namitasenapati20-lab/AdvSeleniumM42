package productTest;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import BaseTest.BaseClass;
import genericUtility.ExcelUtility;
import genericUtility.PropertiesFileUtility;
import genericUtility.WebDriverUtility;
import genericUtility.javaUtility;
import objectRepository.CampaignPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.ProductPage;

@Listeners(listenerUtility.ListenerImplemntation.class)


public class ProductTest extends  BaseClass {
	
	@Test(groups="smoke")
	
	public void toCreateProductTest() throws Throwable
	{
	
	
	ExcelUtility eutil = new ExcelUtility();
	javaUtility jutil= new javaUtility();
       
   
   String datereq = jutil.toGetRequiredData(30);

   
   String prodName = eutil.toReadDataFromExcelFile("Product", 1, 0);
	   String productQuantity = eutil.toReadDataFromExcelFile("Product", 1, 1);
	   String price = eutil.toReadDataFromExcelFile("Product", 1, 2);//2
   
       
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

       

}

}

