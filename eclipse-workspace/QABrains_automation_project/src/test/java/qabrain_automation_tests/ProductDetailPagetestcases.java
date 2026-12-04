package qabrain_automation_tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import qabrain_automation.Base.BaseTest;
import qabrain_automation_pages.Loginpage;
import qabrain_automation_pages.ProductCatalogPage;
import qabrain_automation_pages.ProductDetailPage;

public class ProductDetailPagetestcases extends BaseTest {
	
	@Test(priority=1)
	public void BackToProductTCL031() throws InterruptedException {
		Loginpage loginPage = new Loginpage(driver);
        loginPage.login ("test@qabrains.com", "Password123");
		ProductCatalogPage cataloguePage= new ProductCatalogPage (driver);
		cataloguePage.clickOnProductImage();
		 ProductDetailPage productDetailpage=new ProductDetailPage(driver);
		 Assert.assertTrue(cataloguePage.successfullProductpageIsDisplayed());
		 
	}
	@Test(priority=2)
	public void AddtoFavoritesTCL032() throws InterruptedException {
		ProductCatalogPage cataloguePage= new ProductCatalogPage (driver);
		cataloguePage.clickOnProductImage();
		 ProductDetailPage productDetailpage=new ProductDetailPage(driver);
		 productDetailpage.ClickFavoritesBtn();
		 Assert.assertTrue(productDetailpage.AddedToFavoritesMsg());	 
	}
	@Test(dependsOnMethods= {"AddtoFavoritesTCL032"})
	public void RemoveFromFavoritesTCL033() throws InterruptedException {
		 ProductDetailPage productDetailpage=new ProductDetailPage(driver);
		 productDetailpage.ClickFavoritesBtn();
		 Assert.assertTrue(productDetailpage.RemovedFromFavoritesMsg());
		 
	}
	@Test(priority=3)
    public void AddToCartFnTCL033() {
    	 ProductDetailPage productDetailpage=new ProductDetailPage(driver);
		 productDetailpage.ClickAddToCartBtn();
		 Assert.assertTrue(productDetailpage.IsAddedToCartMsgDisplayed());
    }
	@Test(priority=4)
	public void AddtocartSameProductMorethan2TimesTCL034() {
		ProductDetailPage productDetailpage=new ProductDetailPage(driver);
		
		 String initialCount = productDetailpage.getCartCountText();
		 productDetailpage.ClickAddToCartBtn();
		 productDetailpage.ClickAddToCartBtn();

	        Assert.assertTrue(
	            productDetailpage.isCartCountChanged(initialCount),
	            "Cart count did not change from initial value: " + initialCount
	        );
		 
	}
	@Test(priority=5)
	public void IncreaseQntyOfProductTCL035() {
		ProductDetailPage productDetailpage=new ProductDetailPage(driver);
		 String initialcount = productDetailpage.getQuantityValue();
		 productDetailpage.ClickplusBtn();

	        Assert.assertTrue(
	            productDetailpage.quantityCountChanged(initialcount),
	            "Cart count did not change from initial value: " + initialcount
	        );
	}
	@Test(priority=6)
	public void DecreaseQntyOfProductTCL035() {
		ProductDetailPage productDetailpage=new ProductDetailPage(driver);
		 String initialcount = productDetailpage.getQuantityValue();
		 productDetailpage.ClickminusBtn();

	        Assert.assertTrue(
	            productDetailpage.quantityCountChanged(initialcount),
	            "Cart count did not change from initial value: " + initialcount
	        );
	}
	
	
}
