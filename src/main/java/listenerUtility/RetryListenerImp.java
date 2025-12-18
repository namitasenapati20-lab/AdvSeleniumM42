package listenerUtility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryListenerImp implements IRetryAnalyzer {
	
	int count=0;
	int upperlimit=5;

	@Override
	public boolean retry(ITestResult result) {
		
		if (count<upperlimit)
		{
			count++;
			return true;
		}
		return false;
	}
	
	
}
