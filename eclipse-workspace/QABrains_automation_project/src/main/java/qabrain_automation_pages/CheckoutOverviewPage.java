package qabrain_automation_pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutOverviewPage {

	private final By CheckoutoverviewDisplay=By.xpath("//h3[text()='Checkout: Overview']");
	private final By FinishBTn=By.xpath("//span[text()='Finish']");
	private final By cancelbtn=By.xpath("//span[text()='Cancel']");
	
	
	
	
	
	private WebDriverWait wait;
	private JavascriptExecutor js;
	private WebDriver driver;
	
    
    
	  public CheckoutOverviewPage(WebDriver driver) {
			this.driver =driver;
			this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			this.js = (JavascriptExecutor) driver;
		}
	  public boolean ChechoutOverviewPageDisplayed() {
	    	return driver.findElement(CheckoutoverviewDisplay).isDisplayed();
	    }
	  public void BackTOcheckoutFillingPage() {
		
		
	  }
	  public void ClickOnFinishBtn() {
		  WebElement finishbtnwebElement=  wait.until(ExpectedConditions.elementToBeClickable(FinishBTn));
	 	    js.executeScript("arguments[0].click();",  finishbtnwebElement);
		
	  }
	  
	  public void ClickOncancelBtn() {
		  WebElement cancelbtnwebElement=  wait.until(ExpectedConditions.elementToBeClickable(cancelbtn));
	 	    js.executeScript("arguments[0].click();",  cancelbtnwebElement);
		
	  }
	   
}
