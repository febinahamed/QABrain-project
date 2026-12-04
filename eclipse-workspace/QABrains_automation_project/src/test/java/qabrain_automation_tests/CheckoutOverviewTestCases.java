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

public class CheckoutOverviewTestCases extends BaseTest{

	@Test(priority=1)
	public void NavigationContnueBTNfrminfPageWITHOUTfillingDETAILS() throws InterruptedException {
		Loginpage loginPage = new Loginpage(driver);
        loginPage.login("test@qabrains.com", "Password123");
        ProductCatalogPage cataloguepage= new ProductCatalogPage (driver);
		cataloguepage.clickOnAddToCartfromproduct1();
		cataloguepage.ClickcartIcon();
	CartPage cartpage=new CartPage(driver);
	cartpage.clickcheckoutButton();
	CheckoutInformationPage checkoutinformationpage=new CheckoutInformationPage(driver);
	checkoutinformationpage.ClickOnContinue();
	CheckoutOverviewPage checkoutoverviewpage= new CheckoutOverviewPage(driver);
	Assert.assertFalse(checkoutoverviewpage.ChechoutOverviewPageDisplayed());
	}
	@Test(priority=3)
	public void NavigationContnueBTNfrminfPageWITHfillingDETAILS() {
		CheckoutInformationPage checkoutinformationpage=new CheckoutInformationPage(driver);
		checkoutinformationpage.FilloutCOLoumns();
		checkoutinformationpage.ClickOnContinue();
		CheckoutOverviewPage checkoutoverviewpage= new CheckoutOverviewPage(driver);
		Assert.assertTrue(checkoutoverviewpage.ChechoutOverviewPageDisplayed());
	}
	@Test(priority=4)
	public void FinishBTnNavigation() throws InterruptedException {
		CheckoutOverviewPage checkoutoverviewpage= new CheckoutOverviewPage(driver);
		checkoutoverviewpage.ClickOnFinishBtn();
		OrderCompletedPage obj=new OrderCompletedPage(driver);
		Assert.assertTrue(obj.OrdercompletedMSgDisplayed());
	}
	@Test(priority=2)
	public void cancelbuttonNavigation() {
		CheckoutOverviewPage checkoutoverviewpage= new CheckoutOverviewPage(driver);
		checkoutoverviewpage.ClickOncancelBtn();
		CheckoutInformationPage checkoutinformationpage=new CheckoutInformationPage(driver);
		Assert.assertTrue(checkoutinformationpage.ischeckoutinformationPageDisplayed());
	}
	
	
		
}
