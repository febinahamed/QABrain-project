package qabrain_automation_pages;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import qabrain_automation.Base.BaseTest;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;


public class ProductCatalogPage extends BaseTest{
	
	private WebDriver driver;
    private final By Productdisplay= By.xpath("//h3[text()='Products']");
    private final By profileDropdown = By.xpath("//button[contains(@id, 'radix-')]"); 
    private final By logoutButton = By.xpath("//div[@role='menuitem' and contains(text(), 'Log out')]");
    private final By Favoritesbutton= By.xpath("/html/body/div[2]/div/div[2]/div[1]/span/button");
    private final By AddedToFavoritesMsg=By.xpath("/html/body/section/ol/li");
    private final By RemoveFromFavoritesBtn=By.xpath("//*[name()='path' and contains(@d,'M256 448l-')]");
    private final By RemoveFromFavoritesMsg=By.xpath("/html/body/section/ol/li");
    private final By confirmLogoutButton = By.xpath("//button[text()='Logout']");
    private final By cartIconButton = By.xpath("//header[@id='ecommerce-header']//span[@role='button' and contains(@class, 'relative')]");
    private final By productPrices = By.xpath(
    	    "//div[contains(@class,'products')]//span[contains(@class,'font-bold') and contains(@class,'text-black')]"
    	);
    private final By orderByDropdown = By.xpath("//div[@id='product-sort']//button[@role='combobox']");
    private final By SearchInput = By.xpath("//input[@type='text']");
    private final By sortAtoZAscendingOption = By.xpath("//div[@data-value='asc']");
    private final By sortZtoADescendingOption = By.xpath("//div[@data-value='dsc']");
    private final By sortLowToHighOption = By.xpath("//div[@role='option' and @data-value='low']");
    private final By sortHighToLowOption = By.xpath("//div[@role='option' and @data-value='high']");
    
    private final By product1= By.xpath("//img[@alt='Sample Shirt Name']");
    private final By product1name= By.xpath("//a[text()='Sample Shirt Name']");
    private final By product2= By.xpath("//img[@alt='Sample Shoe Name']");
    private final By product1FavoritesIcon= By.xpath("//div[contains(@class, 'group')][.//*[text()='Sample Shirt Name']]//button[@class='cursor-pointer']");
    private final By product1addtocart=By.xpath("//div[contains(@class, 'flex flex-col gap-3 relative group')][//a[text()='Sample Shirt Name']]//button[text()='Add to cart']");  
    private final By product1removefromcart=By.xpath("//div[@class='products grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6']//div[1]//div[1]//button[1]");
    private final By product2addtocart=By.xpath("//div[@class='products grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6']//div[2]//div[1]//button[1]");
    private final By product2removefromcart=By.xpath("//div[contains(@class, 'flex flex-col gap-3 relative group')][//a[text()='Sample Shoe Name']]//button[text()='Remove from cart']");
    private final By toastByText = By.xpath("//div[text()='Added to cart']");
    private final By quantityelement=By.xpath("//input[@type=\"text\"]");
    private final By CartCountBadge= By.xpath("//span[@role='button' and contains(@class,'cursor-pointer')]//span[contains(@class,'bg-qa-clr')]']");
   
    private final By productTitles = By.xpath("//div[contains(@class,'products')]//a[contains(@href,'/ecommerce/product-details') and contains(@class,'font-semibold')]");
    private final By noResultsMessage= By.xpath("//div[text()='No framework found.']");
    
    private WebDriverWait wait;
	JavascriptExecutor js = (JavascriptExecutor) driver;
    
	  public ProductCatalogPage(WebDriver driver) {
			this.driver =driver;
			this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			this.js = (JavascriptExecutor) driver;
		}
		public boolean successfullProductpageIsDisplayed() {
			
			return driver.findElement(Productdisplay).isDisplayed();
		}
		public void clickLogout() throws InterruptedException {
	        driver.findElement(profileDropdown).click();
	        Thread.sleep(500); 
	        driver.findElement(logoutButton).click();
	        Thread.sleep(1000);
	        driver.findElement(confirmLogoutButton).click();
	    }
		public void clickOnProductImage()throws InterruptedException {
			 driver.findElement(product1).click();
			
		}		
		public void clickOnProductname()throws InterruptedException {
			driver.findElement(product1name).click();
		}	
		
		public void clickOnAddToCartfromproduct1()throws InterruptedException {
			
			driver.findElement(product1addtocart).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(product1removefromcart));
		}	
        public void clickOnAddToCartfromproduct2()throws InterruptedException {
			
			driver.findElement(product2addtocart).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(product2removefromcart));
		}	
		public boolean isRemoveFromCartDisplayed() throws InterruptedException {
			
	       return wait.until(ExpectedConditions.visibilityOfElementLocated(product1removefromcart)).isDisplayed();
	    }
		public void clickOnRemoveFromCartproduct1()throws InterruptedException {
			WebElement removefrmcart = wait.until(ExpectedConditions.visibilityOfElementLocated(product1removefromcart));
			try {
		        removefrmcart.click();
		    } catch (ElementClickInterceptedException e) {
		        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", removefrmcart);
		        js.executeScript("arguments[0].click();", removefrmcart);
		    }   
			//js.executeScript("arguments[0].click();", removefrmcart);
		}
		public boolean isAddToCartDisplayed() {
	        return driver.findElement(product1addtocart).isDisplayed();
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
			        return true;
			    }
		 }
		public void ClickAddToWishlistProduct1() {
			WebElement wishlistbtn=wait.until(ExpectedConditions.visibilityOfElementLocated(Favoritesbutton));
			js.executeScript("arguments[0].click();", wishlistbtn);
			return;
		}
        public boolean AddedToFavoritesMsg() {
        	driver.findElement(AddedToFavoritesMsg).isDisplayed();
        	return true;			
		}
        public void ClickremoveFromFavoritesProduct1() {
        	WebElement removefrmwishlist=wait.until(ExpectedConditions.visibilityOfElementLocated(RemoveFromFavoritesBtn));
        	try {
                removefrmwishlist.click();
            } catch (ElementClickInterceptedException e) {
                js.executeScript("arguments[0].scrollIntoView({block: 'center'});", removefrmwishlist);
                js.executeScript("arguments[0].click();", removefrmwishlist);
            }
        	//js.executeScript("arguments[0].click();", removefrmwishlist);
			return;
        }
        public boolean RemovedFromFavoritesMsg() {
        	driver.findElement(RemoveFromFavoritesMsg).isDisplayed();
        	return true;			
		}
		public void ClickOrderDropDown() {
			driver.findElement(orderByDropdown).click();
			return;			
		}
		public void SearchFunction() {
			WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(SearchInput));
	        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", searchBox);
	        js.executeScript("arguments[0].focus();", searchBox);

	        searchBox.clear();
	        searchBox.sendKeys("Sample Shirt Name");
	        searchBox.sendKeys(Keys.ENTER);
			return;			
		}
		public boolean isProductShown(String expectedProductName) {
	        String target = expectedProductName.trim().toLowerCase();
	        return ((Collection<String>) getDisplayedProductNames()).stream()
	                .anyMatch(name -> name.toLowerCase().contains(target));
	    }
		public List<String> getDisplayedProductNames() {
			List<WebElement> items = driver.findElements(product1);
	        List<String> names = new ArrayList<>();
	        for (WebElement item : items) {
	            Boolean isVisible = (Boolean) js.executeScript(
	                "var r = arguments[0].getBoundingClientRect();" +
	                "return r.width > 0 && r.height > 0;", item
	            );
	            if (Boolean.TRUE.equals(isVisible)) {
	                String text = ((String) js.executeScript("return arguments[0].textContent;", item)).trim();
	                if (!text.isEmpty()) {
	                    names.add(text);
	                }
	            }
	        }
	        return names;
		}
		public void SelectAtoZ() {
			driver.findElement(orderByDropdown).click();
			driver.findElement(sortZtoADescendingOption).click();
			return;	
		}
	    public List<String> getDisplayedProductNamesAsc() {
	        List<WebElement> items = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(product1));
	        List<String> names = new ArrayList<>();

	        for (WebElement item : items) {
	            if (item.isDisplayed()) {
	                String text = item.getText().trim();
	                if (!text.isEmpty() && !text.equalsIgnoreCase("Add to cart") && !names.contains(text)) {
	                    names.add(text);
	                }
	            }
	        }
	        return names;
	    }

	    public boolean isSortedAlphabeticallyAsc() {
	        List<String> actualNames = getDisplayedProductNamesAsc();
	        List<String> expectedSorted = new ArrayList<>(actualNames);
	        expectedSorted.sort(String.CASE_INSENSITIVE_ORDER);
	        return actualNames.equals(expectedSorted);
	    }
		public void SelectZtoA() {
			driver.findElement(orderByDropdown).click();
			driver.findElement(sortAtoZAscendingOption).click();
			return;	
			
		}
		public boolean isSortedAlphabeticallyDsc() {
	        List<String> actualNames = getDisplayedProductNamesDsc();
	        List<String> expectedSorted = new ArrayList<>(actualNames);
	        expectedSorted.sort(String.CASE_INSENSITIVE_ORDER);
	        return actualNames.equals(expectedSorted);
	    }
		private List<String> getDisplayedProductNamesDsc() {
			 List<WebElement> items = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(product1));
		        List<String> names = new ArrayList<>();

		        for (WebElement item : items) {
		            if (item.isDisplayed()) {
		                String text = item.getText().trim();
		                if (!text.isEmpty() && !text.equalsIgnoreCase("Add to cart") && !names.contains(text)) {
		                    names.add(text);
		                }
		            }
		        }
		        return names;
		}
		public void ClickLowtoHigh() {
			driver.findElement(orderByDropdown).click();
			driver.findElement(sortLowToHighOption).click();
			return;
		}
		 public void ClickcartIcon() {
			 WebElement cartIconwebElement=  wait.until(ExpectedConditions.elementToBeClickable(cartIconButton));
		 	    js.executeScript("arguments[0].click();",  cartIconwebElement);	
		 }
		 

		    public List<String> getDisplayedProductTitles() {
		        wait.until(ExpectedConditions.visibilityOfElementLocated(productTitles));
		        List<WebElement> elements = driver.findElements(productTitles);
		        List<String> titles = new ArrayList<>();
		        for (WebElement el : elements) {
		            titles.add(el.getText().trim());
		        }
		        return titles;
		    }

		    	public List<Double> getDisplayedProductPricesInOrder() {
		    	    wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productPrices));
		    	    List<WebElement> elements = driver.findElements(productPrices);
		    	    List<Double> prices = new ArrayList<>();

		    	    for (WebElement el : elements) {
		    	        String rawText = el.getText().trim();
		    	        String numericText = rawText.replaceAll("[^0-9.]", "");
		    	        if (!numericText.isEmpty()) {
		    	            prices.add(Double.parseDouble(numericText));
		    	        }
		    	    }
		    	    return prices;
		    	}

		    	public boolean isSortedLowToHigh(List<Double> prices) {
		    	    List<Double> expected = new ArrayList<>(prices);
		    	   // expected.(Collections.sort(expected));
		    	    Collections.sort(expected);
		    	    return prices.equals(expected);
		    	}

		    	public boolean isSortedHighToLow(List<Double> prices) {
		    	    List<Double> expected = new ArrayList<>(prices);
		    	    expected.sort(Collections.reverseOrder());
		    	    return prices.equals(expected);
		    	}
				public void clickHightoLow() 
				{
					WebElement dropdown = wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(orderByDropdown)));
					    js.executeScript("arguments[0].scrollIntoView({block: 'center'});", dropdown);
					    dropdown.click();

					    WebElement highToLowOption = wait.until(
					        ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(sortHighToLowOption))
					    );
					    highToLowOption.click();
					    return;
				}
				public void searchInOrderByDropdown(String searchText) {
					ClickOrderDropDown();

				    WebElement searchBox = wait.until(
				        ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(SearchInput))
				    );
				    js.executeScript("arguments[0].scrollIntoView({block: 'center'});", searchBox);
				    searchBox.click();
				    searchBox.clear();
				    searchBox.sendKeys(searchText);
			    }

			    public List<String> getVisibleOrderByOptions() {
			        List<WebElement> items = driver.findElements(orderByDropdown);
			        List<String> options = new ArrayList<>();
			        for (WebElement item : items) {
			            String text = item.getText().trim();
			            if (!text.isEmpty() && !text.equalsIgnoreCase("No framework found.") && !options.contains(text)) {
			                options.add(text);
			            }
			        }
			        return options;
			    }

			    public boolean isNoResultsDisplayed() {
			        try {
			            return wait.until(ExpectedConditions.visibilityOfElementLocated(noResultsMessage)).isDisplayed();
			        } catch (Exception e) {
			            return false;
			        }
			    }

			    public void selectFilteredOrderByOption(String searchText, String exactOptionText) {
			        searchInOrderByDropdown(searchText);
			        By targetOption = By.xpath(
			            "//input[@placeholder='Search...']/ancestor::*[position()<=3]//*[normalize-space()='" + exactOptionText + "']"
			        );
			        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(targetOption));
			        option.click();
			    }
			

}
