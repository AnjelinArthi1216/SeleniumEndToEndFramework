package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.LoggerUtils;
import utils.PropertyUtils;
import utils.WaitUtils;
import utils.WebDriverUtils;


public class DemoWebShopRegistration {
	By ButtonRejectAll = By.xpath("//*[text()='Reject all']");
	By linkRegister = By.xpath("//*[text() = 'Register']");
	By genderMale = By.xpath("//*[@value='M']");
	By genderFemale = By.xpath("//*[@value='F']");
	By inputFirstName = By.name("FirstName");
	By inputLastName = By.name("LastName");
	By inputEmail = By.id("Email");
	By inputPassword = By.id("Password");
	By inputConfirmPassword = By.id("ConfirmPassword");
	By buttonRegister = By.name("register-button");
	By messageWrongEmail = By.xpath("//*[text()='Wrong email']");
	By messagePasswordMismatch = By.xpath("//*[text()='The password and confirmation password do not match.']");
	By messageFirstNameRequired = By.xpath("//*[text()='First name is required.']");
	By linkLogOut = By.className("ico-logout");
	
	private static WebDriver driver;
	WaitUtils waitUtils;
	
	//Initialization of driver
	public DemoWebShopRegistration() {
		this.driver = WebDriverUtils.getDriver();
		waitUtils = new WaitUtils(driver);
	}
	
	//To check whether the pop-up with Reject All button appears or not when opening in private mode
	public Boolean VerifyIfRejectButtonAppears() {
		try {
			driver.findElement(ButtonRejectAll);
			return true;
			}
		catch(Exception Ignore) {
			return false;
			}
		}
	
	//To click on Reject button if the pop-up appears in private mode
	public void rejectPopup() {
		if(VerifyIfRejectButtonAppears()) {
			driver.findElement(ButtonRejectAll).click();
		}
	}
	
	//Launch the URL
	public static void launchWebSite(){
		driver.get(PropertyUtils.getProperty("URL"));
	}
	
	//Click on Register Link from Demo Web Shop Home page
	public void clickOnRegisterLink() {
		
		waitUtils.waitUntiltheElementIsVisible(linkRegister);
		driver.findElement(linkRegister).click();
	}
	
	//Enter Personal Details for Gender - Male
	public void enterPersonalDetailsMale(String Email, String FirstName , String LastName) {
		waitUtils.waitUntiltheElementIsVisible(inputEmail);
		driver.findElement(genderMale).click();
		driver.findElement(inputEmail).clear();
		driver.findElement(inputEmail).sendKeys(Email);
		driver.findElement(inputFirstName).clear();
		driver.findElement(inputFirstName).sendKeys(FirstName);
		driver.findElement(inputLastName).clear();
		driver.findElement(inputLastName).sendKeys(LastName);
		LoggerUtils.logExtentReport("Entered the following details for registration"+Email+", "+FirstName+", "+LastName);
	}
	
	//Enter Personal Details for Gender - Female
	public void enterPersonalDetailsFemale(String Email, String FirstName , String LastName) {
		waitUtils.waitUntiltheElementIsVisible(inputEmail);
		driver.findElement(genderFemale).click();
		driver.findElement(inputEmail).clear();
		driver.findElement(inputEmail).sendKeys(Email);
		driver.findElement(inputFirstName).clear();
		driver.findElement(inputFirstName).sendKeys(FirstName);
		driver.findElement(inputLastName).clear();
		driver.findElement(inputLastName).sendKeys(LastName);
		LoggerUtils.logExtentReport("Entered the following details for registration"+Email+", "+FirstName+", "+LastName);
	}
	
	//Verify "Wrong Email" message appears when invalid email is entered
	public boolean verifyWrongEmailError() {
		//driver.findElement(By.xpath("//*[text()='Wrong email']"));
//		try {
//		driver.findElement(messageWrongEmail).isDisplayed();
//		return true;
//		}catch(Exception e) {
//			System.out.println("No Error appeared on entering invalid Email!!!!");
//			return false;
//		}
		if(driver.findElement(messageWrongEmail).isDisplayed()) {
			LoggerUtils.logExtentReport("Error message for invalid email format displayed as expected!");
			return true;
		}else {
			LoggerUtils.logExtentReport("No Error Message displayed when expected");
			return false;
		}
	}
	
	public boolean verifyPasswordMismatchError() {
		if(driver.findElement(messagePasswordMismatch).isDisplayed()) {
			LoggerUtils.logExtentReport("Error message for password mismatch displayed as expected!");
			return true;
		}else {
			LoggerUtils.logExtentReport("No Error Message displayed when expected");
			return false;
		}
	}
	
	public boolean verifyFirstNameRequiredMessage() {
		if(driver.findElement(messageFirstNameRequired).isDisplayed()) {
			LoggerUtils.logExtentReport("Error message for empty firstname displayed as expected!");
			return true;
		}else {
			LoggerUtils.logExtentReport("No Error Message displayed when expected");
			return false;
		}
	}
	
	//Enter Password
	public void enterPassword(String password) {
		driver.findElement(inputPassword).clear();
		driver.findElement(inputPassword).sendKeys(password);
		LoggerUtils.logExtentReport("Password entered:"+password);
	}
	
	//Enter Confirm Password
	public void enterConfirmPassword(String confirmPassword) {
		driver.findElement(inputConfirmPassword).clear();
		driver.findElement(inputConfirmPassword).sendKeys(confirmPassword);
		LoggerUtils.logExtentReport("Password entered:"+confirmPassword);
	}
	
	//Click on Register Button
	public void clickOnRegisterButton() {
		driver.findElement(buttonRegister).click();
	}
	
	public void clickLogOut() {
		waitUtils.waitUntiltheElementIsVisible(linkLogOut);
		driver.findElement(linkLogOut).click();
	}
	
}
