package qabrain_automation_tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import qabrain_automation.Base.BaseTest;
import qabrain_automation_pages.FooterPage;
import qabrain_automation_pages.Loginpage;

public class FootertestClasses extends BaseTest {


	@Test(priority=1 )
    public void verifyDiscussionLinkWindowHandling() throws InterruptedException {
		Loginpage loginPage = new Loginpage(driver);
        loginPage.login("test@qabrains.com", "Password123");
        String originalWindow = getDriver().getWindowHandle();

        FooterPage footerPage = new FooterPage(getDriver());
        String openedUrl = footerPage.navigateToDiscussionAndReturnUrl();

        Assert.assertTrue(
            openedUrl.contains("qabrains.com/discussion"),
            "Expected Discussion URL, but got: " + openedUrl
        );
        Assert.assertEquals(
            getDriver().getWindowHandle(),
            originalWindow,
            "Driver should return to the original parent window"
        );
	}

	@Test(priority=2 )
    public void verifyAboutUsLinkWindowHandling() throws InterruptedException {
        String originalWindow = getDriver().getWindowHandle();

        FooterPage footerPage = new FooterPage(getDriver());
        String openedUrl = footerPage.navigateToAboutUsAndReturnUrl();

        Assert.assertTrue(
            openedUrl.contains("qabrains.com/about"),
            "Expected Discussion URL, but got: " + openedUrl
        );
        Assert.assertEquals(
            getDriver().getWindowHandle(),
            originalWindow,
            "Driver should return to the original parent window"
        );
}
	@Test(priority=3 )
    public void verifyTermsAndConditionsLinkWindowHandling() throws InterruptedException {
        String originalWindow = getDriver().getWindowHandle();

        FooterPage footerPage = new FooterPage(getDriver());
        String openedUrl = footerPage.navigateToTermsAndConditionsAndReturnUrl();

        Assert.assertTrue(
            openedUrl.contains("qabrains.com/terms"),
            "Expected Discussion URL, but got: " + openedUrl
        );
        Assert.assertEquals(
            getDriver().getWindowHandle(),
            originalWindow,
            "Driver should return to the original parent window"
        );
}
	@Test(priority=4 )
    public void verifyPrivacyPolicyLinkWindowHandling() throws InterruptedException {
        String originalWindow = getDriver().getWindowHandle();

        FooterPage footerPage = new FooterPage(getDriver());
        String openedUrl = footerPage.navigateToPrivacyPolicyAndReturnUrl();

        Assert.assertTrue(
            openedUrl.contains("qabrains.com/policy"),
            "Expected Discussion URL, but got: " + openedUrl
        );
        Assert.assertEquals(
            getDriver().getWindowHandle(),
            originalWindow,
            "Driver should return to the original parent window"
        );
}
	@Test(priority=5 )
    public void verifyWebTestingLinkWindowHandling() throws InterruptedException {
        String originalWindow = getDriver().getWindowHandle();

        FooterPage footerPage = new FooterPage(getDriver());
        String openedUrl = footerPage.navigateToWebTestingAndReturnUrl();

        Assert.assertTrue(
            openedUrl.contains("qabrains.com/topics/web-testing"),
            "Expected Discussion URL, but got: " + openedUrl
        );
        Assert.assertEquals(
            getDriver().getWindowHandle(),
            originalWindow,
            "Driver should return to the original parent window"
        );
}
	@Test(priority=6 )
    public void verifyInterviewQuestionsLinkWindowHandling() throws InterruptedException {
        String originalWindow = getDriver().getWindowHandle();

        FooterPage footerPage = new FooterPage(getDriver());
        String openedUrl = footerPage.navigateToInterviewQuestionsAndReturnUrl();

        Assert.assertTrue(
            openedUrl.contains("qabrains.com/topics/interview-questions"),
            "Expected Discussion URL, but got: " + openedUrl
        );
        Assert.assertEquals(
            getDriver().getWindowHandle(),
            originalWindow,
            "Driver should return to the original parent window"
        );
}
	@Test(priority=7 )
    public void verifyTestingFrameworkLinkWindowHandling() throws InterruptedException {
        String originalWindow = getDriver().getWindowHandle();

        FooterPage footerPage = new FooterPage(getDriver());
        String openedUrl = footerPage.navigateToTestingFrameworkAndReturnUrl();

        Assert.assertTrue(
            openedUrl.contains("qabrains.com/topics/testing-framework"),
            "Expected Discussion URL, but got: " + openedUrl
        );
        Assert.assertEquals(
            getDriver().getWindowHandle(),
            originalWindow,
            "Driver should return to the original parent window"
        );
}
	@Test(priority=8 )
    public void verifySeeMoreLinkWindowHandling() throws InterruptedException {
        String originalWindow = getDriver().getWindowHandle();

        FooterPage footerPage = new FooterPage(getDriver());
        String openedUrl = footerPage.navigateToSeeMoreAndReturnUrl();

        Assert.assertTrue(
            openedUrl.contains("qabrains.com/topics"),
            "Expected Discussion URL, but got: " + openedUrl
        );
        Assert.assertEquals(
            getDriver().getWindowHandle(),
            originalWindow,
            "Driver should return to the original parent window"
        );
}
	@Test(priority=12 )
    public void verifySupportLinkWindowHandling() throws InterruptedException {
        String originalWindow = getDriver().getWindowHandle();

        FooterPage footerPage = new FooterPage(getDriver());
        String openedUrl = footerPage.navigateTosUpportgmailcomAndReturnUrl();

        Assert.assertTrue(
            openedUrl.contains("support@gmail.com"),
            "Expected Discussion URL, but got: " + openedUrl
        );
        Assert.assertEquals(
            getDriver().getWindowHandle(),
            originalWindow,
            "Driver should return to the original parent window"
        );
}
	@Test(priority=9)
    public void verifylinkedlnLinkWindowHandling() throws InterruptedException {
        String originalWindow = getDriver().getWindowHandle();

        FooterPage footerPage = new FooterPage(getDriver());
        String openedUrl = footerPage.navigateToLinkedLnAndReturnUrl();
        System.out.println(openedUrl);
        Assert.assertTrue(
            openedUrl.equals("https://www.linkedin.com/showcase/qabrainscom"),
            "Expected linkedln URL, but got: " + openedUrl
        );
       Assert.assertEquals(
            getDriver().getWindowHandle(),
            originalWindow,
            "Driver should return to the original parent window"
        );
	
}
	@Test(priority=10)
    public void verifyFacebookLinkWindowHandling() throws InterruptedException {
        String originalWindow = getDriver().getWindowHandle();

        FooterPage footerPage = new FooterPage(getDriver());
        String openedUrl = footerPage.navigateToFacebookAndReturnUrl();

        Assert.assertTrue(
            openedUrl.contains("www.facebook.com/qabrainscom"),
            "Expected Discussion URL, but got: " + openedUrl
        );
        Assert.assertEquals(
            getDriver().getWindowHandle(),
            originalWindow,
            "Driver should return to the original parent window"
        );
	
}
	@Test(priority=10)
    public void verifyyoutubeLinkWindowHandling() throws InterruptedException {
        String originalWindow = getDriver().getWindowHandle();

        FooterPage footerPage = new FooterPage(getDriver());
        String openedUrl = footerPage.navigateToYouTubeAndReturnUrl();

        Assert.assertTrue(
            openedUrl.contains("www.youtube.com/@QABrains"),
            "Expected Discussion URL, but got: " + openedUrl
        );
        Assert.assertEquals(
            getDriver().getWindowHandle(),
            originalWindow,
            "Driver should return to the original parent window"
        );
	
}
}

   
