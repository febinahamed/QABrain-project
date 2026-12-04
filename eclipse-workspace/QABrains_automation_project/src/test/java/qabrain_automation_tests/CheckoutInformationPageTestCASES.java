package qabrain_automation_tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import qabrain_automation.Base.BaseTest;
import qabrain_automation_pages.CartPage;
import qabrain_automation_pages.CheckoutInformationPage;
import qabrain_automation_pages.Loginpage;
import qabrain_automation_pages.ProductCatalogPage;

public class CheckoutInformationPageTestCASES  extends BaseTest  {
	

	@Test(priority=1)
	
	public void CheckoutNavigationFrmCart() throws InterruptedException {
		 Loginpage loginPage = new Loginpage(driver);
	        loginPage.login("test@qabrains.com", "Password123");
	        ProductCatalogPage cataloguepage= new ProductCatalogPage (driver);
			cataloguepage.clickOnAddToCartfromproduct1();
			cataloguepage.ClickcartIcon();
		CartPage cartpage=new CartPage(driver);
		cartpage.clickcheckoutButton();
		CheckoutInformationPage checkoutinformationpage=new CheckoutInformationPage(driver);
		Assert.assertTrue(checkoutinformationpage.ischeckoutinformationPageDisplayed());
	}
	@Test(priority=3)
	public void CancelBtnNavGtn() {
		CheckoutInformationPage checkoutinformationpage=new CheckoutInformationPage(driver);
		checkoutinformationpage.clickOnCncelBtn();
		CartPage cartpage=new CartPage(driver);
		Assert.assertTrue(cartpage.successfullCartpageIsDisplayed());
	
	}
	@Test(priority=2)
	public void verifyCheckoutEmailMatchesAccountAndIsNonEditable() {
		CheckoutInformationPage checkoutinformationpage=new CheckoutInformationPage(driver);
		String expectedEmail = "test@qabrains.com";
		String actualEmail = checkoutinformationpage.getDisplayedEmail();
        Assert.assertEquals(
                actualEmail,
                expectedEmail,
                "Checkout email should match the logged-in account email."
        );

        Assert.assertTrue(
                checkoutinformationpage.isEmailReadOnlyOrDisabled(),
                "Checkout email field should be read-only or disabled so it cannot be changed."
        );
    }
	}

