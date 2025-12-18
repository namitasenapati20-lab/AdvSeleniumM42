package listenerUtility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import BaseTest.BaseClass;

public class ListenerImplemntation implements ITestListener, ISuiteListener {
	
	ExtentSparkReporter spark;
	ExtentReports report;
	ExtentTest test;
	

	@Override
	public void onStart(ISuite suite) {
		
		Date date= new Date();
		String newDate = date.toString().replace(":", "_").replace(":", "_");//newdate wont override the old screenshot
		spark = new ExtentSparkReporter("./AdvanceReport/report_"+newDate+".html");
		spark.config().setDocumentTitle("Ninza CRM");
		spark.config().setReportName("CRM");
		spark.config().setTheme(Theme.DARK);
		
		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("ubuntu", "Wayland");
		
		Reporter.log("Report Config", true);;
		
	}

	@Override
	public void onFinish(ISuite suite) {
		
		report.flush();//to backup the report
		Reporter.log("Report backup", true);;

		
	}

	@Override
	public void onTestStart(ITestResult result) {
		
		
	    test = report.createTest(result.getMethod().getMethodName());
	    test.log(Status.INFO,"==="+result.getMethod().getMethodName()+"Execution Started===");
	    
		//Reporter.log("==="+result.getMethod().getMethodName()+"Execution Started===");
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		
		test.log(Status.PASS,"==="+result.getMethod().getMethodName()+"Execution Success===");
		//Reporter.log("==="+result.getMethod().getMethodName()+"Execution Success===");

		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
	 String testName = result.getMethod().getMethodName();//to get the test name in screenshot
		
		
		Date date= new Date();
		String newDate = date.toString().replace(":", "_").replace(":", "_");//newdat wont override the old screenshot
		
    	TakesScreenshot tks = (TakesScreenshot) BaseClass.sdriver;//to take screenshot while the test case is failing
		//File temp = tks.getScreenshotAs(OutputType.FILE);
    	String temp = tks.getScreenshotAs(OutputType.BASE64);
    	test.addScreenCaptureFromBase64String(temp); 	
	   //File dest = new File("./ScreenShots/takeSS_"+ testName+""+newDate+".png");
    	test.log(Status.FAIL, "==="+result.getMethod().getMethodName()+"execution Failed");
//	          
//	          try {                                //in case test case failed
//				FileHandler.copy(temp, dest);
//			} catch (IOException e) {             //in case getting exception it will handle the exception
//				e.printStackTrace();
//			}
		
		//Reporter.log("==="+result.getMethod().getMethodName()+testName+"Execution Failure===");

		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
		//Reporter.log("==="+result.getMethod().getMethodName()+"Execution Success===");
		test.log(Status.SKIP,"==="+result.getMethod().getMethodName()+"Execution Success===");

		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	

}
