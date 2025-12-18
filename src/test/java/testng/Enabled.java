package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Enabled {
	
	@Test
	public void virat()
	{
		Reporter.log("Virat scored 183", true);
	}

	@Test
	public void dhoni()
	{
		Reporter.log("dhoni scored 183", true);
	}

	@Test(enabled=false)
	public void sachin()
	{
		Reporter.log("Sachin scored 200", true);
	}

	

}
