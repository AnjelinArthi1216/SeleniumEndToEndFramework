package utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertyUtils {
	private static String projectPath = System.getProperty("user.dir");
	private static Properties prop = new Properties();
	private static FileInputStream file;
	
	public static void setProperty() {
		try {
			file = new FileInputStream(projectPath+"/src/test/resources/config.properties");
			try {
				prop.load(file);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				throw new RuntimeException(e);
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			throw new RuntimeException(e);
		}
	}
	
	public static String getProperty(String key) {
		return prop.getProperty(key);
		
	}
	
	public static String getProjectPath() {
		return projectPath;
	}
	
 
}
