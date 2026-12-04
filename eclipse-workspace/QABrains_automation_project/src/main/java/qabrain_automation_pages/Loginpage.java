package qabrain_automation_pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import qabrain_automation.Base.BaseTest;

public class Loginpage  extends BaseTest{
	
	private WebDriver driver;
    private final By username= By.name("email");
    private final By password= By.id("password");
    private final By loginbutton=By.xpath("//button[@type='submit']");
    private final By emptyEmailMsg=By.xpath("//p[text()='Email is a required field']");
    private final By emptypasswordMsg=By.xpath("//p[text()='Password is a required field']");
    private final By passwordincorrectmsg=By.xpath("//p[text()='Password is incorrect.']");
    private final By usernameincorrectmsg=By.xpath("//p[text()='Username is incorrect.']");
    private final By loginheader=By.xpath("//h2[text()='Login']");
    private final By loadingSpinner = By.xpath("//button[@type='submit']//svg");
    private final By disabledLoginButton = By.xpath("//button[@type='submit' and @disabled]");
	
	public Loginpage(WebDriver driver) {
		this.driver =driver;
		}
public void login(String Username, String Password) throws InterruptedException {
		
		driver.findElement(username).clear();
		driver.findElement(password).clear();
	
		driver.findElement(username).sendKeys(Username);
		driver.findElement(password).sendKeys(Password);
		driver.findElement(loginbutton).click();
		Thread.sleep(1000);
}

public String getPasswordAttributeType() {
    return driver.findElement(password).getAttribute("type");
}


public boolean invalidusernameisDisplayed() {
	
	return driver.findElement(usernameincorrectmsg).isDisplayed();
	
}

public boolean invalidpasswordisDisplayed() {
	
	return driver.findElement(passwordincorrectmsg).isDisplayed();
	
}
public boolean isUserOnLoginPage() {
    return driver.findElement(loginheader).isDisplayed();
}
public boolean emptyEmailmsgDisplayed() {
	return driver.findElement(emptyEmailMsg).isDisplayed();
	
}
public boolean emptyPasswordmsgDisplayed() {
	return driver.findElement(emptypasswordMsg).isDisplayed();
	
}
}