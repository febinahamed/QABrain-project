package qabrain_automation_tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import qabrain_automation.Base.BaseTest;
import qabrain_automation_pages.CartPage;
import qabrain_automation_pages.CheckoutInformationPage;
import qabrain_automation_pages.CheckoutOverviewPage;
import qabrain_automation_pages.Loginpage;
import qabrain_automation_pages.OrderCompletedPage;
import qabrain_automation_pages.ProductCatalogPage;

public class OrdercompletedPageTestCases extends BaseTest{

	@Test(priority=1)
	public void cartBadfeRestAfterFinish() throws InterruptedException {
		Loginpage loginPage = new Loginpage(driver);
        loginPage.login("test@qabrains.com", "Password123");
        ProductCatalogPage cataloguepage= new ProductCatalogPage (driver);
		cataloguepage.clickOnAddToCartfromproduct1();
		cataloguepage.ClickcartIcon();
	CartPage cartpage=new CartPage(driver);
	cartpage.clickcheckoutButton();
	CheckoutInformationPage checkoutinformationpage=new CheckoutInformationPage(driver);
	checkoutinformationpage.FilloutCOLoumns();
	checkoutinformationpage.ClickOnContinue();
	CheckoutOverviewPage checkoutoverviewpage= new CheckoutOverviewPage(driver);
	checkoutoverviewpage.ClickOnFinishBtn();
	OrderCompletedPage obj=new OrderCompletedPage(driver);
	String badgeCount = obj.getCartBadgeText();
    Assert.assertTrue(
        badgeCount.equals("0") || badgeCount.isEmpty(),
        "Expected cart badge count to reset to 0 or disappear, but was: " + badgeCount
    );
	}
	@Test(priority=2)
	public void continueshoppingNvgtn() {
		OrderCompletedPage obj=new OrderCompletedPage(driver);
		obj.clickOncontinueShopppinBtn();
		ProductCatalogPage cataloguepage= new ProductCatalogPage (driver);
		Assert.assertTrue(cataloguepage.successfullProductpageIsDisplayed());
		
	}
	@Test(priority=3)
	public void LOgoNavgtn() {
		ProductCatalogPage cataloguepage= new ProductCatalogPage (driver);
		cataloguepage.ClickcartIcon();
	CartPage cartpage=new CartPage(driver);
	cartpage.Clicklogo();
	Assert.assertTrue(cataloguepage.successfullProductpageIsDisplayed());
	}
}
