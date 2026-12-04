package qabrain_automation_pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
	
	private final By YourCart= By.xpath("//h3[text()='Your Cart']");
	private final By plusbtn= By.xpath("//button[text()='+']");
	private final By minusbtn=By.xpath("//button[text()='-']");
	private final By quantityvalue=By.xpath("//div[contains(@class,'cart-list')]"
			+ "//p[normalize-space()='Quantity']/following-sibling::div"
			+ "//span[contains(@class,'rounded')]");
	private final By unitPriceText = By.xpath(
			"//p[normalize-space()='Price']/following-sibling::p"
	    );
	private final By lineSubtotalText = By.xpath(
	        "//p[normalize-space()='Total']/following-sibling::p"
	    );
	private final By product1RemovefromCarticon=By.xpath("//div[@id='cart']//h3[normalize-space()='Sample Shirt Name']/following-sibling::button[normalize-space()='Remove']");
	private final By cartempty=
			By.xpath(" //h1[text()='Your cart is empty.']");
	private final By removepopup=By.xpath("//div[@role='dialog']//button[text()='Remove']");
	private final By imgProduct1= By.xpath("//img[@alt='Sample Shirt Name']");   
	private final By checkoutIcon=By.xpath("//span[text()='Checkout']");
	private final By ContinueShoppingNvn=By.xpath("//span[text()='Continue Shopping']");
	 private final By profileDropdown = By.xpath("//button[contains(@id, 'radix-')]");
	 private final By favoritesbtn = By.xpath("//div[text()='Favorites']");
	 private final By logoNvgtn=By.xpath("//a[@href='/ecommerce']");   
	    
	    
	    private WebDriverWait wait;
		private JavascriptExecutor js;
		private WebDriver driver;	    
		  public CartPage(WebDriver driver) {
				this.driver =driver;
				this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
				this.js = (JavascriptExecutor) driver;
			}
			
			public boolean successfullCartpageIsDisplayed() {
				
				return driver.findElement(YourCart).isDisplayed();
			}
			private double parseAmount(String rawText) {
		        String cleaned = rawText.replaceAll("[^0-9.]", "");
		        return cleaned.isEmpty() ? 0.0 : Double.parseDouble(cleaned);
		    }

		    public int getQuantity() {
		        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(quantityvalue));
		        return Integer.parseInt(el.getText().trim().replaceAll("\\D+", ""));
		    }

		    public double getUnitPrice() {
		        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(unitPriceText));
		        return parseAmount(el.getText());
		    }

		    public double getLineTotal() {
		        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(lineSubtotalText));
		        return parseAmount(el.getText());
		    }

		    public void clickPlusButton() {
		        WebElement plusBtn = wait.until(ExpectedConditions.elementToBeClickable(plusbtn));
		        plusBtn.click();
		    }

		    public boolean waitForLineTotalToUpdate(double previousTotal) {
		        try {
		            return wait.until(drv -> Math.abs(getLineTotal() - previousTotal) > 0.001);
		        } catch (Exception e) {
		            return false;
		        }
		    }
		    public void clickRemoveButton() {
		        WebElement removeBtn = wait.until(ExpectedConditions.elementToBeClickable(product1RemovefromCarticon));
		        js.executeScript("arguments[0].click();",  removeBtn);
		      
		        WebElement removepopupBtn = wait.until(ExpectedConditions.elementToBeClickable(removepopup));
		        js.executeScript("arguments[0].click();",  removepopupBtn);
		    }
		    public boolean emptycartdisplayed() {
		    	return driver.findElement(cartempty).isDisplayed();
		    }

			public void clickimgProduct1() {
				WebElement imagProduct1 = wait.until(ExpectedConditions.elementToBeClickable(imgProduct1));
		        js.executeScript("arguments[0].click();",  imagProduct1);
				
			}
			public void ClickplusBtn() {
				WebElement PlusbtnwebElement=  wait.until(ExpectedConditions.elementToBeClickable(plusbtn));
		 	    js.executeScript("arguments[0].click();",  PlusbtnwebElement);
			 }
			 public String getQuantityValue() {
				 try {
			            WebElement Qnty = wait.until(ExpectedConditions.visibilityOfElementLocated(quantityvalue));
			            return Qnty.getText().trim();
			        } catch (Exception e) {
			            return "0";
			        }
			    }
			 public boolean quantityCountChanged(String previousCount) {
				    try {
				        return wait.until(drv -> {
				            String currentCount = drv.findElement(quantityvalue).getText().trim();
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
			 public void clickcheckoutButton() {
			        WebElement checkoutBtn = wait.until(ExpectedConditions.elementToBeClickable(checkoutIcon));
			        js.executeScript("arguments[0].click();",  checkoutBtn);
			 }
			 public void clickcontinueShoppingBtn() {
			        WebElement cntshpBtn = wait.until(ExpectedConditions.elementToBeClickable(ContinueShoppingNvn));
			        js.executeScript("arguments[0].click();",  cntshpBtn);
			 }
			 public void clickfavorites() throws InterruptedException {
			        driver.findElement(profileDropdown).click();
			        Thread.sleep(500); 
			        driver.findElement(favoritesbtn).click();
			    }
			 public void Clicklogo() {
				 WebElement logowebElement=  wait.until(ExpectedConditions.elementToBeClickable(logoNvgtn));
			 	    js.executeScript("arguments[0].click();",  logowebElement);
				
			 }

		    
}
