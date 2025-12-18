//package testng;
//
//import java.io.FileInputStream;
//import java.time.Duration;
//
//import org.apache.poi.sl.usermodel.Sheet;
//import org.apache.poi.ss.usermodel.Workbook;
//import org.apache.poi.ss.usermodel.WorkbookFactory;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.annotations.DataProvider;
//import org.testng.annotations.Test;
//
//public class DataProviderForMultidata {
//	
////	@Test(dataProvider="loginDetails")
////	
////	public void login(String username,String password) throws InterruptedException 
////	{
////		WebDriver driver=new ChromeDriver();
////		driver.manage().window().maximize();
////		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
////		driver.get("http://49.249.28.218:8098/");
////		driver.findElement(By.id("username")).sendKeys(username);
////		driver.findElement(By.id("inputPassword")).sendKeys(password);
////		driver.findElement(By.xpath("//button[text()='Sign In'")).click();
////		Thread.sleep(2000);
////		driver.quit();
////	}	
//	
//	@DataProvider
//	public Object[][] loginDetails()
//	{
//		FileInputStream fis = new FileInputStream("./src/test/resources/LoginDetails.xlsx");
//        Workbook wb= WorkbookFactory.create(fis);
//           org.apache.poi.ss.usermodel.Sheet sh = wb.getSheet("Ninza Login");
//        int rowCount = sh.
//        Object[][] objarr=new Object[rowCount][2];
//        for(int i=0;i<=rowCount;i++)
//        {
//        	objarr[i][0]=sh.get
//        }
//        
//        
//		
//	}
//
//}
