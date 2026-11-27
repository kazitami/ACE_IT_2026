package com.ace_it.auto.saucedemo.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ace_it.auto.saucedemo.utilities.ReadPropertiesFile;

public class LoginPage_PageFactory {
	
	WebDriver driver;
	
	
	public LoginPage_PageFactory(WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy (id="login1")
	WebElement username_textfield;
	
	@FindBy (name = "password")
	WebElement password_textfield;
	
	
	@FindBy (name = "password")
	WebElement login_button;
	
	public void enter_login_username_textfield(String username) throws Exception {
		
		//WebElement login_username_textfield = driver.findElement(By.id(ReadPropertiesFile.element_Properties("login_username_textfield_id")));
		username_textfield.sendKeys(username);
	}
	
	public void enter_login_password_textfield(String password) throws Exception {
		
	//	WebElement login_password_textfield = driver.findElement(By.name(ReadPropertiesFile.element_Properties("login_password_textfield_name")));
		password_textfield.sendKeys(password);
	}
	
	
	public void click_login_button() throws Exception {
		
	//	WebElement login_button = driver.findElement(By.id(ReadPropertiesFile.element_Properties("login_button_id")));
		login_button.click();
	}


}
