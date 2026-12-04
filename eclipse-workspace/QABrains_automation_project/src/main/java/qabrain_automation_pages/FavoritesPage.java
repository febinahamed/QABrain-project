package qabrain_automation_pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FavoritesPage {

	private final By FavoritesTitle=By.xpath("//h3[text()='Favorites']");
    private final By RemoveFromFavoritesBtn=By.xpath("//*[@id=\"favorites-wrapper\"]/div/div[1]/span/button");
    private final By RemoveFromFavoritesMsg=By.xpath("/html/body/section/ol/li");
    private final By product1addtocart=By.xpath("//div[contains(@class, 'flex flex-col gap-3 relative group')][//a[text()='Sample Shirt Name']]//button[text()='Add to cart']");  
    private final By product1removefromcart=By.xpath("//div[contains(@class, 'flex flex-col gap-3 relative group')][//a[text()='Sample Shirt Name']]//button[text()='Remove from cart']");
    private final By toastByText = By.xpath("//div[text()='Added to cart']");
    private final By continueshoppingicon = By.xpath("//a[@href='/ecommerce']");
    private final By emptyfavoritesmsg=By.xpath("//*[@id=\"favorites-wrapper\"]/div/h2"); 
    
	private WebDriverWait wait;
	private JavascriptExecutor js;
	private WebDriver driver;	    
	  public FavoritesPage(WebDriver driver) {
			this.driver =driver;
			this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			this.js = (JavascriptExecutor) driver;
		}
	public boolean SuccessfullFavotitesPageDisplayed() {
		return driver.findElement(FavoritesTitle).isDisplayed();
	}
	public void clickOnFavoritesIconProduct1() {
		WebElement favoriteswebElement=  wait.until(ExpectedConditions.elementToBeClickable(RemoveFromFavoritesBtn));
 	    js.executeScript("arguments[0].click();",  favoriteswebElement);
	
	}
	public boolean SuccessfullRemovedFrnFavoritesMsgDisplayed() {
		return driver.findElement(RemoveFromFavoritesMsg).isDisplayed();
	}
	public void ClickAddToCartProduct1() {
		WebElement AddToCartswebElement=  wait.until(ExpectedConditions.elementToBeClickable(product1addtocart));
 	    js.executeScript("arguments[0].click();",  AddToCartswebElement);
	}
	public boolean product1SuccesfULLYAdded() {
		return driver.findElement(product1removefromcart).isDisplayed();
	}
	public void clickRemoveFRomCart() {
		WebElement removefromCartswebElement=  wait.until(ExpectedConditions.elementToBeClickable(product1removefromcart));
 	    js.executeScript("arguments[0].click();", removefromCartswebElement);
	}
	public boolean product1SuccesfULLYRemoved() {
		return driver.findElement(product1addtocart).isDisplayed();
	}
	public void clickContinueShopping() {
		WebElement ContinueShoppingwebElement=  wait.until(ExpectedConditions.elementToBeClickable(continueshoppingicon));
 	    js.executeScript("arguments[0].click();", ContinueShoppingwebElement);
	}
	public boolean EmptyFavoritesMsgDisplayed() {
		return driver.findElement(emptyfavoritesmsg).isDisplayed();
		
	}
}
