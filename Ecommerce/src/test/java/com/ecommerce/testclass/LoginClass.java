package com.ecommerce.testclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ecommerce.pageobjects.AuthenticationPage;

public class LoginClass {
	 WebDriver driver;
	 AuthenticationPage ap;
	@BeforeMethod
	public void action() {
		driver=new ChromeDriver();
		
		driver.get("http://www.automationpractice.pl/index.php?controller=authentication&back=my-account");
		 ap=new AuthenticationPage(driver);
	}
	//@BeforeMethod
	//public void precondition() {
		//driver.quit();
	//}
	
@Test
	public void emptyField() {
		 ap=new AuthenticationPage(driver);
		ap.doKLogin("  ", "  ");
	}

	@Test
	public void invalidEmAILfORMAT() {
		ap.enterEmail("karthiksmshetty23@gmail.com");
		ap.enterPswd("Karthik#45");
	}

}
