package utils;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;


public class WebDriverUtils {
	

    public static WebDriver driver;
    

    
    public static void setDriver() {   
    	PropertyUtils.setProperty();
    	if(PropertyUtils.getProperty("browser").equals("chrome")){
    		driver = new ChromeDriver();
    	}
    	else if(PropertyUtils.getProperty("browser").equals("IE")) {
    		driver = new InternetExplorerDriver();
    	}
    	else if(PropertyUtils.getProperty("browser").equals("Safari")) {
    		driver = new SafariDriver();
    	}
    	else if(PropertyUtils.getProperty("browser").equals("Firefox")){
    		driver = new FirefoxDriver();
    	}else {
    		throw new RuntimeException("No Browser properties found!!!");
    	}
    }
    
    public static WebDriver getDriver() {
    	return driver;
    }
    
    public static void closeBrowser() {
    	driver.close();
    	driver.quit();
    }
    
    
    
    

}
