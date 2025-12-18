package testng;

import org.testng.Assert;
import org.testng.annotations.Test;

public class InVoiceTest {
	
	@Test(retryAnalyzer = listenerUtility.RetryListenerImp.class)
	
	public void invoiceTest()
	
	{
		
		System.out.println("Invoice");
		Assert.assertEquals("hdfc", "hfdc");
	}

}
