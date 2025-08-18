package utils;



import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class BrowserScreenUtils {

	

	public static String getScreenShot() {
		TakesScreenshot screenshot = (TakesScreenshot) WebDriverUtils.getDriver();
		File srcFile = screenshot.getScreenshotAs(OutputType.FILE);
		String destLoc = PropertyUtils.getProjectPath()+"/test-output/png-files/"+DateUtils.getDateTime()+".png";
		
		try {
			FileUtils.copyFile(srcFile, new File(destLoc));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			throw new RuntimeException(e);
		}
		return destLoc;
		
	}
	
	public static void maximizeScreen() {
		WebDriverUtils.getDriver().manage().window().maximize();
	}
	
	public static void minimizeScreen() {
		WebDriverUtils.getDriver().manage().window().minimize();
	}
	
}
