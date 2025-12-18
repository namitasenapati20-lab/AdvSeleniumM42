package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependsOnMethod {
	
	@Test
	public void createAcc()
	{
		Reporter.log("Creatd Successfully", true);
	}
	
	@Test(dependsOnMethods="createAcc")
	public void editAcc()
	{
		Reporter.log("Edited Successfully", true);
	}
	
	@Test(dependsOnMethods= {"editAcc","createAcc"})
	public void deleteAcc()
	{
		Reporter.log("deleted Successfully", true);
	}

}
