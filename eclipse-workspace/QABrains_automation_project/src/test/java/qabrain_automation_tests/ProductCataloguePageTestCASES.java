package qabrain_automation_tests;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import qabrain_automation.Base.BaseTest;
import qabrain_automation_pages.CartPage;
import qabrain_automation_pages.Loginpage;
import qabrain_automation_pages.ProductCatalogPage;
import qabrain_automation_pages.ProductDetailPage;

public class ProductCataloguePageTestCASES extends BaseTest {		

	@Test(priority=0)
	public void NavigationToPrdtPgThrImage() throws InterruptedException {
		Loginpage loginPage = new Loginpage(driver);
        loginPage.login ("test@qabrains.com", "Password123");
		ProductCatalogPage cataloguePage= new ProductCatalogPage (driver);
		cataloguePage.clickOnProductImage();
		 ProductDetailPage productDetailpage=new ProductDetailPage(driver);
		productDetailpage.clickBackToProducts();
		 Assert.assertTrue(productDetailpage.SuccessfullProductDetailpageIsDisplayed());

}
	@Test(priority=1)
	public void NavigationToPrdtPgThrName() throws InterruptedException {
	
		ProductCatalogPage cataloguePage= new ProductCatalogPage (driver);
		cataloguePage.clickOnProductname();
		 ProductDetailPage ProductDetailpage=new ProductDetailPage(driver);
		 ProductDetailpage.clickBackToProducts();
		 Assert.assertTrue(ProductDetailpage.SuccessfullProductDetailpageIsDisplayed());
	}
	@Test(priority=2)
	public void AddToCartFromProductCataloguePage() throws InterruptedException {
		ProductCatalogPage cataloguepage= new ProductCatalogPage (driver);
		cataloguepage.clickOnAddToCartfromproduct1();
		Assert.assertTrue(cataloguepage.isRemoveFromCartDisplayed());
    }
	
	@Test(dependsOnMethods = {"AddToCartFromProductCataloguePage"})
	public void RemoveFromCartPrdctCatalgPg() throws InterruptedException {
		ProductCatalogPage RemoveFromCartproduct1= new ProductCatalogPage (driver);
		RemoveFromCartproduct1.clickOnRemoveFromCartproduct1();
		Assert.assertTrue(RemoveFromCartproduct1.isAddToCartDisplayed());
   }
	@Test(priority=4)
	public void AddToWishlist() {
		ProductCatalogPage cataloguePage= new ProductCatalogPage (driver);
		cataloguePage.ClickAddToWishlistProduct1();
		Assert.assertTrue(cataloguePage.AddedToFavoritesMsg());	
	}
	@Test(dependsOnMethods = {"AddToWishlist"})
	public void RemoveFromFavorites() {
		ProductCatalogPage cataloguePage= new ProductCatalogPage (driver);
		cataloguePage.ClickremoveFromFavoritesProduct1();
		Assert.assertTrue(cataloguePage.RemovedFromFavoritesMsg());	
	}
	
	@Test(priority=3)
	public void Add2DifferentProduct() throws InterruptedException {
		ProductCatalogPage cataloguepage= new ProductCatalogPage (driver);
		
		String initialCount = cataloguepage.getCartCountText();
		cataloguepage.clickOnAddToCartfromproduct1();
		cataloguepage.clickOnAddToCartfromproduct2();

	        Assert.assertTrue(
	        		cataloguepage.isCartCountChanged(initialCount),
	            "Cart count did not change from initial value: " + initialCount
	        );
	}
	@Test(priority=5)
    public void testSearchAndOrderOptionsztoA() throws InterruptedException {

        ProductCatalogPage catalogPage = new ProductCatalogPage(getDriver());
        catalogPage.ClickOrderDropDown();
        catalogPage.SelectZtoA();

        // 3. Fetch displayed titles and verify reverse alphabetical order
        List<String> actualTitles = catalogPage.getDisplayedProductTitles();
        List<String> expectedTitles = new ArrayList<>(actualTitles);
        expectedTitles.sort(Collections.reverseOrder(String.CASE_INSENSITIVE_ORDER));

        Assert.assertEquals(
            actualTitles,
            expectedTitles,
            "Product catalog failed to sort items in reverse alphabetical order (Z to A)"
        );
    }
	@Test(priority=6)
    public void testSearchAndOrderOptionsAtoZ() throws InterruptedException {

        ProductCatalogPage catalogPage = new ProductCatalogPage(getDriver());
        catalogPage.ClickOrderDropDown();
        catalogPage.SelectAtoZ();
        List<String> actualTitles = catalogPage.getDisplayedProductTitles();
        List<String> expectedTitles = new ArrayList<>(actualTitles);
        expectedTitles.sort(Collections.reverseOrder(String.CASE_INSENSITIVE_ORDER));

        Assert.assertEquals(
            actualTitles,
            expectedTitles,
            "Product catalog failed to sort items in reverse alphabetical order (Z to A)"
        );
    }
	@Test(priority=7)
    public void testSearchAndOrderOptionsLowtoHigh() throws InterruptedException {

		ProductCatalogPage catalogPage = new ProductCatalogPage(getDriver());
	    catalogPage.ClickLowtoHigh();
	    List<Double> lowToHighPrices = catalogPage.getDisplayedProductPricesInOrder();
	    System.out.println("Prices (Low to High): " + lowToHighPrices);
	    Assert.assertTrue(
	        catalogPage.isSortedLowToHigh(lowToHighPrices)
	    );
	}
	@Test(priority=8)
    public void testSearchAndOrderOptionsHighToLow() throws InterruptedException {

        ProductCatalogPage catalogPage = new ProductCatalogPage(getDriver());
        catalogPage.clickHightoLow();
        List<Double> highToLowPrices = catalogPage.getDisplayedProductPricesInOrder();
        System.out.println("Prices (High to Low): " + highToLowPrices);
        Assert.assertTrue(
    	        catalogPage.isSortedHighToLow(highToLowPrices)
    	    );
	}
            
	

	
	@Test(priority=13)
	public void CartNavigationTCL037() throws InterruptedException {
		ProductCatalogPage cataloguePage= new ProductCatalogPage (driver);
		cataloguePage.ClickcartIcon();
		CartPage cartpage=new CartPage(driver);
		 Assert.assertTrue(cartpage.successfullCartpageIsDisplayed());
	}
	@Test(priority=9)
    public void verifyOrderByDropdownSearchFunctionalityH() {
        
        ProductCatalogPage catalogPage = new ProductCatalogPage(getDriver());
        catalogPage.searchInOrderByDropdown("H");
        List<String> matchingOptions = catalogPage.getVisibleOrderByOptions();
        Assert.assertTrue(
            matchingOptions.contains("High to Low (Price)"),
            "Expected 'High to Low (Price)' in filtered options, got: " + matchingOptions
        );
	}
        @Test(priority=10)
        public void verifyOrderByDropdownSearchFunctionalityA() {
        ProductCatalogPage catalogPage = new ProductCatalogPage(getDriver());
        catalogPage.searchInOrderByDropdown("A");
        List<String> matchingOptions = catalogPage.getVisibleOrderByOptions();
        Assert.assertTrue(
            matchingOptions.contains("A to Z (Ascending)"),
            "Expected 'A to Z (Ascending)' in filtered options, got: " + matchingOptions
        );

       catalogPage.selectFilteredOrderByOption("A", "A to Z (Ascending)");
    }
        @Test(priority=11)
        public void verifyOrderByDropdownSearchFunctionalityL() {
        ProductCatalogPage catalogPage = new ProductCatalogPage(getDriver());
        catalogPage.searchInOrderByDropdown("L");
        List<String> matchingOptions = catalogPage.getVisibleOrderByOptions();
        Assert.assertTrue(
            matchingOptions.contains("Z to A (Descending)"),
            "Expected 'Z to A (Descending)' in filtered options, got: " + matchingOptions
        );
        //catalogPage.selectFilteredOrderByOption("Z", "Z to A (Descending)");  
	
}
        @Test(priority=12)
        public void verifyOrderByDropdownSearchFunctionalityZ() {
        ProductCatalogPage catalogPage = new ProductCatalogPage(getDriver());
        catalogPage.searchInOrderByDropdown("L");
        List<String> matchingOptions = catalogPage.getVisibleOrderByOptions();
        Assert.assertTrue(
            matchingOptions.contains("Low to High (Price)"),
            "Expected 'Low to High (Price)' in filtered options, got: " + matchingOptions
        );
       // catalogPage.selectFilteredOrderByOption("L", "Low to High (Price)");  
	  
}
}