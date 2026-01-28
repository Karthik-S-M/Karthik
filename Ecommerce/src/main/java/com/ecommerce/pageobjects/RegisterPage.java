package com.ecommerce.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class RegisterPage {
	private WebDriver driver;
	private By emailTf=By.id("email_create");
	private By creatBtn=By.id("SubmitCreate");
	private By titleRadio=By.id("id_gender1");
	private By fnTf=By.id("customer_firstname");
	private By lnTf=By.id("customer_lastname");
	//private By emailTf1=By.id("email");
	private By pswTf1=By.id("passwd");
	private By dayDrop=By.id("days");
	private By monthDrop=By.id("months");
	private By yearDrop=By.id("years");
	private By registerBtn=By.id("submitAccount");
	
	
	public RegisterPage(WebDriver driver) {
		this.driver=driver;
	}
	public void enterEmail(String emailValue) {
		driver.findElement(emailTf).sendKeys(emailValue);
	}
	public void clickcreate() {
		driver.findElement(creatBtn).click();
	}
	
	
	
	
	public void clMr() {
		driver.findElement(titleRadio).click();
	}
	public void enterFn(String enterFnValue) {
		driver.findElement(fnTf).sendKeys(enterFnValue);
	}
	public void enterln(String enterlnValue) {
		driver.findElement(lnTf).sendKeys(enterlnValue);
	}
	public void enterpswd(String enterpswValue) {
		driver.findElement(pswTf1).sendKeys(enterpswValue);
	}
	public void clickDay() {
		driver.findElement(dayDrop).click();
	}
	public void clickMon() {
		driver.findElement(monthDrop).click();
	}
	public void clickYr() {
		driver.findElement(yearDrop).click();
	}
	public void clickCreate() {
		driver.findElement(registerBtn).click();
	}
	
	
	public void register(String enterFnValue,String enterlnValue,String enterpswValue) {
		driver.findElement(titleRadio).click();
		driver.findElement(fnTf).sendKeys(enterFnValue);
		driver.findElement(lnTf).sendKeys(enterlnValue);
		driver.findElement(pswTf1).sendKeys(enterpswValue);
		driver.findElement(dayDrop);//.click();
		
		driver.findElement(monthDrop).click();
		driver.findElement(yearDrop).click();
		driver.findElement(registerBtn).click();
		
	}
	
	
	
	
}
