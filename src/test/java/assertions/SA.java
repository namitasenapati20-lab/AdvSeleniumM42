package assertions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SA {
	
	@Test
public void demo() {
		
		String expectedTitle = "Instagram";
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.instagram.com/");
		String actualTitle = driver.getTitle();
	    SoftAssert soft= new org.testng.asserts.SoftAssert();
		
	    soft.assertEquals(actualTitle, expectedTitle);
		System.out.println("Step1");
		System.out.println("Step2");
		soft.assertAll();



}
}
