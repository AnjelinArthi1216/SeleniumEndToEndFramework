package utils;


import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;




public class LoggerUtils {

	private static ExtentReports extent;
    private static ExtentSparkReporter spark;
    private static ExtentTest test;
    public static String projectPath = System.getProperty("user.dir");
    private static Properties prop = new Properties();
    private static Logger logger;
    
    
    
    
    public static void reportSetup() {
    	extent = new ExtentReports();
    	spark = new ExtentSparkReporter(projectPath+"/test-output/extent-report/extent-reportsparkReporterfile.html");
    	extent.attachReporter(spark);
    	
    	logger =LogManager.getLogger(LoggerUtils.class);
    }
	
    public static void extentCreateTest(String result) {
    	test = extent.createTest(result);
    }
    
    public static void logExtentReport(String info) {
    	String destLoc = BrowserScreenUtils.getScreenShot();
    	test.log(Status.INFO, info,MediaEntityBuilder.createScreenCaptureFromPath(destLoc).build());
    	logger.info(info);
    }
    
    public static void getExtentResultPass(String resultPass) {
    	
    	//test.log(Status.PASS, resultPass,MediaEntityBuilder.createScreenCaptureFromPath(resultPass+".png").build());
    	test.log(Status.PASS, resultPass);
    	test.addScreenCaptureFromPath(resultPass+".png", "Test Passed!!!");
    	logger.info(resultPass);
    }
    
    public static void getExtentResultFail(String resultFail) {
    	//test.log(Status.FAIL, resultFail,MediaEntityBuilder.createScreenCaptureFromPath(resultFail+".png").build());
    	test.log(Status.PASS, resultFail);
    	test.addScreenCaptureFromPath(resultFail+".png", "Test failed...");
    	logger.info(resultFail);
    }
    
    public static void logInfo(String message) {
    	logger.info(message);
    }
    
    public static void extentScreenCapture(String title) {
    	test.addScreenCaptureFromPath(title+".png", title);
    }
    
    public static void extentFlush() {
    	extent.flush();
    }
}
