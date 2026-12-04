package qabrain_automation_pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OrderCompletedPage {

	private final By orderfinishmsg=By.xpath("//h3[text()='Thank you for your order!']");
    private final By CartCountBadge= By.xpath("//span[@role='button' and contains(@class,'cursor-pointer')]//span[contains(@class,'bg-qa-clr')]']");
    private final By ContinueShoppingbtn= By.xpath("//span[text()='Continue Shopping']");
    
    
    
    
    
	private WebDriverWait wait;
	private JavascriptExecutor js;
	private WebDriver driver;
	
    
    
	  public OrderCompletedPage(WebDriver driver) {
			this.driver =driver;
			this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			this.js = (JavascriptExecutor) driver;
		}
	
	public boolean OrdercompletedMSgDisplayed() {
		return driver.findElement(orderfinishmsg).isDisplayed();
		 
	  }
	public String getCartBadgeText() {
        try {
            WebElement badge = driver.findElement(CartCountBadge);
            return badge.getText().trim();
        } catch (Exception e) {
            // Returns "0" if badge element disappears post-checkout
            return "0";
        }
    }
	public void clickOncontinueShopppinBtn() {
		WebElement continueshoppingbtnwebElement=  wait.until(ExpectedConditions.elementToBeClickable(ContinueShoppingbtn));
 	    js.executeScript("arguments[0].click();",  continueshoppingbtnwebElement);
	
	}
}

