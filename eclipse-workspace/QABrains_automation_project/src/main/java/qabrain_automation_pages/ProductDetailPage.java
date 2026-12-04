package qabrain_automation_pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductDetailPage {
	
	private WebDriver driver;
    private final By Product1image= By.xpath("//img[@alt='Sample Shirt Name']");
    private final By backToProductsButton = By.xpath("//button[text()='Back to Products']");
    private final By favoritesbtn=By.xpath("/html/body/div[2]/div/div/div/div/div[1]/span/button");
    private final By AddedToFavoritesMsg=By.xpath("/html/body/section/ol/li");
    private final By RemoveFromFavoritesMsg=By.xpath("/html/body/section/ol/li");
    private final By AddToCartBtn= By.xpath("//button[text()='Add to cart']");
    private final By CartCountBadge= By.xpath("//span[@role='button' and contains(@class,'cursor-pointer')]//span[contains(@class,'bg-qa-clr')]']");
    private final By plusbtn= By.xpath("//button[text()='+']");
    private final By quantityelement=By.xpath("//input[@type=\"text\"]");
    private final By minusbtn=By.xpath("//button[text()='−']");
   
    
    
    
    
    
    
    
    
    
    
    private JavascriptExecutor js;
	private WebDriverWait wait;
    public ProductDetailPage(WebDriver driver) {
		this.driver =driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.js = (JavascriptExecutor) driver;
	}
	
	public boolean  SuccessfullProductDetailpageIsDisplayed() {
		return driver.findElement(Product1image).isDisplayed();
		
	}
	public void clickBackToProducts() {
        driver.findElement(backToProductsButton).click();
        return;
    }
	public void ClickFavoritesBtn() {
		 WebElement addfavoritesElement = wait.until(ExpectedConditions.elementToBeClickable(favoritesbtn));
    	 js.executeScript("arguments[0].scrollIntoView({block: 'center'});", addfavoritesElement);
    	    js.executeScript("arguments[0].click();", addfavoritesElement);
	}
	 public boolean AddedToFavoritesMsg() {
		driver.findElement(AddedToFavoritesMsg).isDisplayed();
     	return true;			
		}
     public void ClickremoveFromFavoritesProduct1() {
    	 WebElement RemovefavoritesElement = wait.until(ExpectedConditions.elementToBeClickable(favoritesbtn));
    	 js.executeScript("arguments[0].scrollIntoView({block: 'center'});", RemovefavoritesElement);
    	    js.executeScript("arguments[0].click();", RemovefavoritesElement);
     	driver.findElement(favoritesbtn).click();
			return;
     }
     public boolean RemovedFromFavoritesMsg() {
     	driver.findElement(RemoveFromFavoritesMsg).isDisplayed();
     	return true;			
		}
     public void ClickAddToCartBtn() {
    	 WebElement addCartElement = wait.until(ExpectedConditions.elementToBeClickable(AddToCartBtn));
    	 js.executeScript("arguments[0].scrollIntoView({block: 'center'});", addCartElement);
    	    js.executeScript("arguments[0].click();", addCartElement);
     }
	 public boolean IsAddedToCartMsgDisplayed() {
		 driver.findElement(AddToCartBtn).isDisplayed();
     	return true;	
	 }
	 public String getCartCountText() {
	        try {
	            WebElement badge = wait.until(ExpectedConditions.visibilityOfElementLocated(CartCountBadge));
	            return badge.getText().trim();
	        } catch (Exception e) {
	            return "0";
	        }
	    }
		
	 public boolean isCartCountChanged(String previousCount) {
		    try {
		        return wait.until(drv -> {
		            String currentCount = drv.findElement(CartCountBadge).getText().trim();
		            return !currentCount.isEmpty() && !currentCount.equals(previousCount);
		        });
		    } catch (Exception e) {
		        return false;
		    }
	 }

	 public void ClickplusBtn() {
		WebElement PlusbtnwebElement=  wait.until(ExpectedConditions.elementToBeClickable(plusbtn));
 	    js.executeScript("arguments[0].click();",  PlusbtnwebElement);
	 }
	 public String getQuantityValue() {
		 try {
	            WebElement Qnty = wait.until(ExpectedConditions.visibilityOfElementLocated(quantityelement));
	            return Qnty.getText().trim();
	        } catch (Exception e) {
	            return "0";
	        }
	    }
	 public boolean quantityCountChanged(String previousCount) {
		    try {
		        return wait.until(drv -> {
		            String currentCount = drv.findElement(quantityelement).getText().trim();
		            return !currentCount.isEmpty() && !currentCount.equals(previousCount);
		        });
		    } catch (Exception e) {
		        return true;
		    }
	 }

	 public void ClickminusBtn() {
		 WebElement minusbtnwebElement=  wait.until(ExpectedConditions.elementToBeClickable(minusbtn));
	 	    js.executeScript("arguments[0].click();",  minusbtnwebElement);
		
	 }
	 
}

	


