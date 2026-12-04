package qabrain_automation_tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import qabrain_automation.Base.BaseTest;
import qabrain_automation_pages.CartPage;
import qabrain_automation_pages.FavoritesPage;
import qabrain_automation_pages.Loginpage;
import qabrain_automation_pages.ProductCatalogPage;
import qabrain_automation_pages.ProductDetailPage;

public class CartPagrTestcases extends BaseTest {

	
	@Test(priority=1)
    public void verifyPriceDoublesOnPlusClick() throws InterruptedException {
		 Loginpage loginPage = new Loginpage(driver);
	        loginPage.login("test@qabrains.com", "Password123");
	        ProductCatalogPage cataloguepage= new ProductCatalogPage (driver);
			cataloguepage.clickOnAddToCartfromproduct1();
			cataloguepage.ClickcartIcon();
		CartPage cartpage=new CartPage(driver);
	
        int initialQty = cartpage.getQuantity();
        double initialTotal = cartpage.getLineTotal();
        double expectedDoubledTotal = initialTotal * 2.0;

        cartpage.clickPlusButton();
        Assert.assertTrue(
            cartpage.waitForLineTotalToUpdate(initialTotal),
            "Total price did not update after clicking '+' button."
        );

        int updatedQty = cartpage.getQuantity();
        double updatedTotal = cartpage.getLineTotal();

        Assert.assertEquals(updatedQty, initialQty + 1, "Quantity did not increment by 1.");
        Assert.assertEquals(
            updatedTotal,
            expectedDoubledTotal,
            0.01,
            "Expected price total to double from " + initialTotal + " to " + expectedDoubledTotal +
            ", but found " + updatedTotal
        );
    }
	@Test(priority=5)
	public void removefromcartAndEmptyCartStateTCLO() {
		CartPage cartpage=new CartPage(driver);
		cartpage.clickRemoveButton();
		Assert.assertTrue(cartpage.emptycartdisplayed());
	}
	@Test(priority=2)
	public void NvgtntoPrdtCatalgPgByImg() {
		CartPage cartpage=new CartPage(driver);
		cartpage.clickimgProduct1();
		ProductCatalogPage cataloguepage= new ProductCatalogPage (driver);
		Assert.assertTrue(cataloguepage.successfullProductpageIsDisplayed());
	}
	@Test(priority=3)
	public void IncreaseQntyOfProductTCL0() {
		CartPage cartpage=new CartPage(driver);
		 String initialcount = cartpage.getQuantityValue();
		 cartpage.ClickplusBtn();

	        Assert.assertTrue(
	        		cartpage.quantityCountChanged(initialcount),
	            "Cart count did not change from initial value: " + initialcount
	        );
	}
	@Test(priority=4)
	public void DecreaseQntyOfProductTCL0() {
		CartPage cartpage=new CartPage(driver);
		 String initialcount = cartpage.getQuantityValue();
		 cartpage.ClickminusBtn();

	        Assert.assertTrue(
	        		cartpage.quantityCountChanged(initialcount),
	            "Cart count did not change from initial value: " + initialcount
	        );
	}
	@Test(priority=6)
	public void ContinueShoppingNavgN() {
		CartPage cartpage=new CartPage(driver);
		cartpage.clickcontinueShoppingBtn();
		ProductCatalogPage cataloguepage= new ProductCatalogPage (driver);
		Assert.assertTrue(cataloguepage.successfullProductpageIsDisplayed());
	}
	@Test(priority=7)
	public void NavgnToFavorites() throws InterruptedException {
		CartPage cartpage=new CartPage(driver);
		cartpage.clickfavorites();
		FavoritesPage favoritespage=new FavoritesPage(driver);
		Assert.assertTrue(favoritespage.SuccessfullFavotitesPageDisplayed());
	}
	
	
}
