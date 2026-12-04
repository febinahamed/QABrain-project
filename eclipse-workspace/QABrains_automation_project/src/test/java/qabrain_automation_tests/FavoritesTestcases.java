package qabrain_automation_tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import qabrain_automation.Base.BaseTest;
import qabrain_automation_pages.CartPage;
import qabrain_automation_pages.FavoritesPage;
import qabrain_automation_pages.Loginpage;
import qabrain_automation_pages.ProductCatalogPage;

public class FavoritesTestcases extends BaseTest{

	@Test(priority=3)
	public void RemoveFRMFavoritesAndemptyfavoritesState() throws InterruptedException {
		FavoritesPage favoritespage=new FavoritesPage(driver);
		favoritespage.clickOnFavoritesIconProduct1();
		Assert.assertTrue(favoritespage.SuccessfullRemovedFrnFavoritesMsgDisplayed());
		Assert.assertTrue(favoritespage.EmptyFavoritesMsgDisplayed());
	}
	@Test(priority=1)
	public void AddToCartFromFavoritesPage()throws InterruptedException {
		Loginpage loginPage = new Loginpage(driver);
        loginPage.login("test@qabrains.com", "Password123");
        ProductCatalogPage cataloguePage= new ProductCatalogPage (driver);
		cataloguePage.ClickAddToWishlistProduct1();
		CartPage cartpage=new CartPage(driver);
		cartpage.clickfavorites();
		FavoritesPage favoritespage=new FavoritesPage(driver);
		favoritespage.ClickAddToCartProduct1();
		Assert.assertTrue(favoritespage.product1SuccesfULLYAdded());
	}
	@Test(priority=2)
	public void RemoveFromCartFromFavoritesPage()throws InterruptedException {
		FavoritesPage favoritespage=new FavoritesPage(driver);
		favoritespage.clickRemoveFRomCart();
		Assert.assertTrue(favoritespage.product1SuccesfULLYRemoved());
		
	}
	@Test (priority=4)
	public void ContinueShoppingNvgtn() {
		FavoritesPage favoritespage=new FavoritesPage(driver);
		favoritespage.clickContinueShopping();
		ProductCatalogPage cataloguePage= new ProductCatalogPage (driver);
		Assert.assertTrue(cataloguePage.successfullProductpageIsDisplayed());
	}	
	@Test(priority=5)
	public void ReaddingRemovedFavorite()throws InterruptedException {
        ProductCatalogPage cataloguePage= new ProductCatalogPage (driver);
		cataloguePage.ClickAddToWishlistProduct1();
		CartPage cartpage=new CartPage(driver);
		cartpage.clickfavorites();
		FavoritesPage favoritespage=new FavoritesPage(driver);
		favoritespage.ClickAddToCartProduct1();
		Assert.assertTrue(favoritespage.product1SuccesfULLYAdded());
}
}