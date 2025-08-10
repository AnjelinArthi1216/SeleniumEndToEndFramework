package tests;


import java.io.IOException;
import java.lang.reflect.Method;

import java.util.Random;


import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import common.TestngListeners;
import pages.DemoWebShopRegistration;
import utils.PropertyUtils;
import utils.WebDriverUtils;


@Listeners(TestngListeners.class)
public class AllRegistrationTests {
	
	DemoWebShopRegistration registerationPage;
	Random random = new Random();
	int randomNum;

	@BeforeMethod
	public void beforeEachTestSetup(Method method) {
		randomNum = random.nextInt(1000);
	}
	
	@Test
	public void RegisterwithValidInformation() {
		//TestngListeners.test.log(Status.INFO, "The Test - RegisterwithValidInformation is now getting started");
		registerationPage = new DemoWebShopRegistration();
		DemoWebShopRegistration.launchWebSite();
		//logger.logExtentReport("Launched the DemoWebShop URL.");
		registerationPage.rejectPopup();
		registerationPage.clickOnRegisterLink();
		//logger.info("Registeration Link is clicked.");
		registerationPage.enterPersonalDetailsMale("randomemail"+randomNum+"@gmail.com", PropertyUtils.getProperty("FirstName"), PropertyUtils.getProperty("LastName"));
		//logger.logExtentReport("Personal Details for Male is entered.");
		//extentReport.screenCapture();
		registerationPage.enterPassword("abcd1234");
		registerationPage.enterConfirmPassword("abcd1234");
		//extentReport.screenCapture();
		//logger.info("Initial Password and Confirm Password is entered.");
		registerationPage.clickOnRegisterButton();
		//logger.info("The User is now registered.");
		//test.pass(MediaEntityBuilder.createScreenCaptureFromPath("img.png").build());
		//extentReport.screenCapture();
		registerationPage.clickLogOut();
		//test.pass(MediaEntityBuilder.createScreenCaptureFromPath("img.png").build());
		//extentReportConfig.returnPassMessage();
		//test.log(Status.INFO, "The Test - RegisterwithValidInformation successfully performed registration with valid details");
	}
	
	@Test
	public void RegisterwithUnmatchPassword(){
		//test.log(Status.INFO, "The Test - RegisterwithUnmatchPassword is now getting started");
		registerationPage = new DemoWebShopRegistration();
		DemoWebShopRegistration.launchWebSite();
		//logger.info("Launched the DemoWebShop URL.");
		registerationPage.rejectPopup();
		registerationPage.clickOnRegisterLink();
		//logger.info("Registeration Link is clicked.");
		registerationPage.enterPersonalDetailsMale("randomemail"+randomNum+"@gmail.com", PropertyUtils.getProperty("FirstName"), PropertyUtils.getProperty("LastName"));
		//test.log(Status.INFO, "Details entered with mismatching password and confirm password");
		//logger.info("Personal Details for Male is entered.");
//		extentReport.screenCapture();
		registerationPage.enterPassword("abcd1234");
		registerationPage.enterConfirmPassword("abcd");
//		extentReport.screenCapture();
		//logger.info("Different initial Password and Confirm Password is entered.");
		registerationPage.clickOnRegisterButton();
		registerationPage.verifyPasswordMismatchError();
		//test.fail(MediaEntityBuilder.createScreenCaptureFromPath("img.png").build());
		//logger.info("Error message for password mismatch is validated");
		//test.log(Status.INFO, "Error message for password mismatch is validated");
		registerationPage.enterPersonalDetailsMale("randomemail"+randomNum+"@gmail.com", PropertyUtils.getProperty("FirstName"), PropertyUtils.getProperty("LastName"));
		//logger.info("Personal Details for Male is entered.");
		registerationPage.enterPassword("abcd1234");
		registerationPage.enterConfirmPassword("abcd1234");
//		extentReport.screenCapture();
		//logger.info("Initial Password and Confirm Password is entered.");
		registerationPage.clickOnRegisterButton();
		//logger.info("The User is now registered.");
		//test.pass(MediaEntityBuilder.createScreenCaptureFromPath("img.png").build());
//		extentReport.screenCapture();
		registerationPage.clickLogOut();
//		extentReport.returnFailMessage();
		
	}
	
	@Test
	public void RegisterwithNoFirstName(){
		registerationPage = new DemoWebShopRegistration();
		DemoWebShopRegistration.launchWebSite();
		//logger.info("Launched the DemoWebShop URL.");
		registerationPage.rejectPopup();
		registerationPage.clickOnRegisterLink();
		//logger.info("Registeration Link is clicked.");
		registerationPage.enterPersonalDetailsMale("randomemail"+randomNum+"@gmail.com", " ", PropertyUtils.getProperty("LastName"));
		//logger.info("Personal Details for Male is entered with empty first name");
//		extentReport.screenCapture();
		registerationPage.enterPassword("abcd1234");
		registerationPage.enterConfirmPassword("abcd1234");
//		extentReport.screenCapture();
		//logger.info("Initial Password and Confirm Password is entered.");
		registerationPage.clickOnRegisterButton();
		registerationPage.verifyFirstNameRequiredMessage();
		//logger.info("Error Message appeared when manatory first name left empty");
		//test.fail(MediaEntityBuilder.createScreenCaptureFromPath("img.png").build());
//		extentReport.screenCapture();
		registerationPage.enterPersonalDetailsMale("randomemail"+randomNum+"@gmail.com", PropertyUtils.getProperty("FirstName"), PropertyUtils.getProperty("LastName"));
		//logger.info("Personal Details for Male is entered.");
//		extentReport.screenCapture();
		registerationPage.enterPassword("abcd1234");
		registerationPage.enterConfirmPassword("abcd1234");
		//logger.info("Initial Password and Confirm Password is entered.");
//		extentReport.screenCapture();
		registerationPage.clickOnRegisterButton();
		//logger.info("The User is now registered.");
		//test.pass(MediaEntityBuilder.createScreenCaptureFromPath("img.png").build());
//		extentReport.screenCapture();
		registerationPage.clickLogOut();
	}
	
	@Test
	public void RegisterwithInvalidEmail(){
		registerationPage = new DemoWebShopRegistration();
		DemoWebShopRegistration.launchWebSite();
		//logger.info("Launched the DemoWebShop URL.");
		registerationPage.rejectPopup();
		registerationPage.clickOnRegisterLink();
		//logger.info("Registeration Link is clicked.");
		registerationPage.enterPersonalDetailsMale("testng", PropertyUtils.getProperty("FirstName"), PropertyUtils.getProperty("LastName"));
		//logger.info("Personal Details for Male is entered with invalid email format");
		registerationPage.enterPassword("abcd1234");
		registerationPage.enterConfirmPassword("abcd1234");
		//logger.info("Initial Password and Confirm Password is entered.");
		registerationPage.clickOnRegisterButton();
		registerationPage.verifyWrongEmailError();
		//logger.info("Error Message validated for invalid email");
		//test.fail(MediaEntityBuilder.createScreenCaptureFromPath("img.png").build());
		registerationPage.enterPersonalDetailsMale("randomemail"+randomNum+"@gmail.com", PropertyUtils.getProperty("FirstName"), PropertyUtils.getProperty("LastName"));
		//logger.info("Personal Details for Male is entered.");
		registerationPage.enterPassword("abcd1234");
		registerationPage.enterConfirmPassword("abcd1234");
		//logger.info("Initial Password and Confirm Password is entered.");
		registerationPage.clickOnRegisterButton();
		//logger.info("The User is now registered.");
		//test.pass(MediaEntityBuilder.createScreenCaptureFromPath("img.png").build());
//		extentReport.screenCapture();
		registerationPage.clickLogOut();
	}
		
	@AfterTest
	public void tearDown() {
		WebDriverUtils.closeBrowser();
//		driver.close();
//		driver.quit();
		//extentReport.extentFlush();

	}

}
