package com.ace_it.auto.saucedemo.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.ace_it.auto.saucedemo.utilities.ReadPropertiesFile;

public class InitializeBrowser {
	
	public WebDriver driver;
	
	@BeforeMethod
	public  void launchBrowser() throws Exception {
		
		
		if (ReadPropertiesFile.config_Properties("browserName").equalsIgnoreCase("chrome")) {
			
			driver = new ChromeDriver();
		
		} else if (ReadPropertiesFile.config_Properties("browserName").equalsIgnoreCase("edge")) {
		
			driver = new EdgeDriver();

		} else if (ReadPropertiesFile.config_Properties("browserName").equalsIgnoreCase("safari")) {
			
			driver = new SafariDriver();

		}
		else {
			driver = new ChromeDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.get(ReadPropertiesFile.config_Properties("applicationURL"));
		
	//	return driver;
		
	}
	
	@AfterMethod
	public void tearDown() {
		//driver.quit();
	}
	
	
}
