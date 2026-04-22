package tests;


import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest_invalid_credential extends BaseTest{

	@Test
	public void name() {
		
	LoginPage lg=new LoginPage(driver);
	lg.login("amir", "serethe");
	
	String actualtext=driver.findElement(By.xpath("//div[@id=\"login_button_container\"]/div/form/div[3]")).getText();
	String expectedtext="Epic sadface: Username and password do not match any user in this service";
	assertEquals(actualtext, expectedtext);
	}
}
