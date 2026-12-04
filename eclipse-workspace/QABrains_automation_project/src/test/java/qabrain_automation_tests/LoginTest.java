package qabrain_automation_tests;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import qabrain_automation.Base.BaseTest;
import qabrain_automation_pages.Loginpage;
import qabrain_automation_pages.ProductCatalogPage;
import utils.ExcelUtils;


public class LoginTest extends BaseTest{
	
	@Test(priority=5)
	public void validlogin() throws InterruptedException {
		 Loginpage loginpage=new Loginpage (driver);
		 ProductCatalogPage successLogin= new ProductCatalogPage (driver);
		 loginpage.login ("test@qabrains.com", "Password123");
		  Assert.assertTrue(successLogin.successfullProductpageIsDisplayed()); }
	
	@Test(priority=0)
	public void testPasswordMasking() {
	    Loginpage loginPage = new Loginpage(driver);
	    String fieldType = loginPage.getPasswordAttributeType();
	    Assert.assertEquals(fieldType, "password", "Password field is not masked!");
	}
	@Test(priority=0)
	public void invalidUsernameTest() throws InterruptedException {
		 Loginpage loginpage=new Loginpage (driver);
		 loginpage.login ("test@qbrains.com", "Password123");
		  Assert.assertTrue(loginpage.invalidusernameisDisplayed()); 	
	}
	@Test(priority=1)
	public void invalidpasswordTest() throws InterruptedException {
		 Loginpage loginpage=new Loginpage (driver);
		 loginpage.login ("test@qabrains.com", "Password12");
		  Assert.assertTrue(loginpage.invalidpasswordisDisplayed()); 	
	}
	@Test(priority=2)
	public void casesensitivitytestemail() throws InterruptedException {
		Loginpage loginpage=new Loginpage (driver);
	 loginpage.login ("TEST@qbrains.com", "Password123");
	  Assert.assertTrue(loginpage.invalidusernameisDisplayed());
	}
	@Test(priority=3)
	public void casesensitivitypasswordTest() throws InterruptedException {
		 Loginpage loginpage=new Loginpage (driver);
		 loginpage.login ("test@qabrains.com", "password123");
		  Assert.assertTrue(loginpage.invalidpasswordisDisplayed()); 	
	}
	@Test(priority=4)
	public void emptycoloumslogin() throws InterruptedException {
		 Loginpage loginpage=new Loginpage (driver);
		 loginpage.login ("", "");
		 Assert.assertTrue(loginpage.emptyEmailmsgDisplayed());
		  Assert.assertTrue(loginpage.emptyPasswordmsgDisplayed()); 	
	}
	
	@Test(priority=6)
	public void testUserLogout() throws InterruptedException {
        Loginpage loginPage = new Loginpage(driver);
        ProductCatalogPage catalogPage = new ProductCatalogPage(driver);
        catalogPage.clickLogout();
        
        boolean isOnLogin = loginPage.isUserOnLoginPage();
        Assert.assertTrue(isOnLogin, "Logout Failed: User was not redirected back to the login page!");
    }
	
	}

