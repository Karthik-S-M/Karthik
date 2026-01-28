package com.ecommerce.testclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ecommerce.pageobjects.RegisterPage;

public class RegisterTestclass {
	WebElement dayDrop;
	WebElement monthDrop;
	WebElement yearDrop;
	 WebDriver driver;
	 RegisterPage rp;
	 @BeforeMethod
	public void preCondtion() {
	 driver=new ChromeDriver();
	 driver.get("http://www.automationpractice.pl/index.php?controller=authentication&back=my-account#account-creation");
	 rp=new RegisterPage(driver);
	}
	@Test
	public void enterEmail() {
		rp.enterEmail("abcd@gmail.com");
		rp.clickcreate();
	}
	
	//public void drop() {
	//WebElement dayDrop;
	//Select s=new Select(dayDrop);
//	s.selectByIndex(1);
	//Select s1=new Select(monthDrop);
	//s1.selectByIndex(1);
	//Select s2=new Select(yearDrop);
	////s2.selectByIndex(1);
	
	
	
	public void Register() {
		rp.register("Karthik", "shetty", "Karthik#45");
		
	}


}
