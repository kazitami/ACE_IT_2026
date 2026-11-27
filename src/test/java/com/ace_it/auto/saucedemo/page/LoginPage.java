package com.ace_it.auto.saucedemo.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.ace_it.auto.saucedemo.utilities.ReadPropertiesFile;

public class LoginPage {
	
	WebDriver driver;
	
	
	public LoginPage(WebDriver driver){
		this.driver = driver;
		//Hello
	}
	
	
	public void enter_login_username_textfield(String username) throws Exception {
		
		WebElement login_username_textfield = driver.findElement(By.id(ReadPropertiesFile.element_Properties("login_username_textfield_id")));
		login_username_textfield.sendKeys(username);
	}
	
	public void enter_login_password_textfield(String password) throws Exception {
		
		WebElement login_password_textfield = driver.findElement(By.name(ReadPropertiesFile.element_Properties("login_password_textfield_name")));
		login_password_textfield.sendKeys(password);
	}
	
	
	public void click_login_button() throws Exception {
		
		WebElement login_button = driver.findElement(By.id(ReadPropertiesFile.element_Properties("login_button_id")));
		login_button.click();
	}


}
