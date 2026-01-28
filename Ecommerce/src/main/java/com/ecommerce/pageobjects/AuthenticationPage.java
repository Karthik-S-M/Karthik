package com.ecommerce.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AuthenticationPage {
	private WebDriver driver;
  private	By emailTf=By.id("email");
  private	By pswTf=By.id("passwd");
  private	By lgnBtn=By.id("SubmitLogin");
  
  public AuthenticationPage(WebDriver driver) {
	  this.driver=driver;
  }
  public void enterEmail(String emailValue) {
	  driver.findElement(emailTf).sendKeys(emailValue);
  }
  public void enterPswd(String pswdValue) {
	  driver.findElement(pswTf).sendKeys(pswdValue);
  }
  public void loginBtn() {
	  driver.findElement(lgnBtn).click();
  }
  public void doKLogin(String emailValue,String pswdValue) {
	  driver.findElement(emailTf).sendKeys(emailValue);
	  driver.findElement(pswTf).sendKeys(pswdValue);
	  driver.findElement(lgnBtn).click();
	  
  }

}
