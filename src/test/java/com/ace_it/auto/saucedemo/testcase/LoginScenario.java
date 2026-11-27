package com.ace_it.auto.saucedemo.testcase;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.ace_it.auto.saucedemo.base.InitializeBrowser;
import com.ace_it.auto.saucedemo.data.DataProviderClass;
import com.ace_it.auto.saucedemo.page.LoginPage;
import com.ace_it.auto.saucedemo.utilities.ReadPropertiesFile;


public class LoginScenario extends InitializeBrowser{
	
	
	@Test
	public void tc01_input_valid_credential() throws Exception {
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enter_login_username_textfield(ReadPropertiesFile.config_Properties("username"));
		loginpage.enter_login_password_textfield(ReadPropertiesFile.config_Properties("password"));
		loginpage.click_login_button();
	}
	
	@Test(dataProvider = "login_data" , dataProviderClass= DataProviderClass.class)
	public void tc02_input_Invalid_credential(String username, String password) throws Exception {
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enter_login_username_textfield(username);
		loginpage.enter_login_password_textfield(password);
		loginpage.click_login_button();
	}
	
	
	
	@DataProvider(name = "login_data")
	public Object login_data() {
		Object[][] data = {{"standard_user","secret_sauce"},
				{"locked_out_user","secret_sauce"},
				{"problem_user","secret_sauce"}};
		return data;
	}

}
