package com.ace_it.auto.saucedemo.data;

import org.testng.annotations.DataProvider;

public class DataProviderClass {
	
	@DataProvider(name = "login_data")
	public Object login_data() {
		Object[][] data = {{"standard_user","secret_sauce"},
				{"locked_out_user","secret_sauce"},
				{"problem_user","secret_sauce"}};
		return data;
	}

}
