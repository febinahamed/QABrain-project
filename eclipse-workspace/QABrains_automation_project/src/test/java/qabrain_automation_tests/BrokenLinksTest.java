package qabrain_automation_tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import qabrain_automation.Base.BaseTest;
import qabrain_automation_pages.BrokenLinksCheckerPage;
import qabrain_automation_pages.Loginpage;

public class BrokenLinksTest extends BaseTest {

    @Test(description = "Scan QA Brains E-Commerce catalog for broken links")
    public void testBrokenLinksOnCatalogPage() throws InterruptedException {
        getDriver().get("https://practice.qabrains.com/ecommerce/login");
        Loginpage loginPage = new Loginpage(getDriver());
        loginPage.login("test@qabrains.com", "Password123");

        BrokenLinksCheckerPage linkChecker = new BrokenLinksCheckerPage(getDriver());
        List<String> brokenLinks = linkChecker.verifyAllLinksOnPage();
        Assert.assertTrue(
            brokenLinks.isEmpty(),
            "Found " + brokenLinks.size() + " broken link(s) on QA Brains E-Commerce site:\n" + String.join("\n", brokenLinks)
        );
    }
}