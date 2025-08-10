package common;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import utils.LoggerUtils;
import utils.PropertyUtils;
import utils.WebDriverUtils;



public class TestngListeners implements ITestListener, ISuiteListener {

	
    public void onStart(ISuite suite){
    	System.out.println("Executing onStart");
    	WebDriverUtils.setDriver();
    	PropertyUtils.setProperty();
    	LoggerUtils.reportSetup();
    }
    
    public void onTestStart(ITestResult result) {
    	System.out.println("Executing onTestStart");
    	LoggerUtils.extentCreateTest(result.getName());
    	//ExtentTest test = extent.createTest(result.getName());
		System.out.println("Started test:" +result.getName());
		
	}
	
	public void onTestFailure(ITestResult result) {
		System.out.println("Test "+result.getName()+"is failed due to "+result.getThrowable().getMessage());
		LoggerUtils.getExtentResultFail("Test "+result.getName()+"is failed due to "+result.getThrowable().getMessage());
	}
	
	public void onTestSuccess(ITestResult result) {
		System.out.println("Test "+result.getName()+"has been executed successfully");
		LoggerUtils.getExtentResultPass("Test "+result.getName()+" is successfully");
		
	}
	public void onFinish(ISuite suite) {
		LoggerUtils.extentFlush();
	}
	
	

}
