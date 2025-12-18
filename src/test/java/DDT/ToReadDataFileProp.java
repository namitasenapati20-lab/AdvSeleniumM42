package DDT;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class ToReadDataFileProp {

	public static void main(String[] args) throws Throwable {
		
		
      FileInputStream fis= new FileInputStream("./src/test/resources/Commondata.properties");
      Properties Prop=new Properties();
      
      Prop.load(fis);
     String BROWSER = Prop.getProperty("Browser");
     String URL = Prop.getProperty("Url");
     String USERNAME= Prop.getProperty("Username");
     String PASSWORD = Prop.getProperty("Password");
     
     System.out.println(BROWSER);
     System.out.println(URL);
     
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
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
     driver.get(URL);
     driver.findElement(By.id("username")).sendKeys(USERNAME);
     driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
     driver.findElement(By.xpath("//button[@type='submit']")).click();

     

      
      
	}

}
