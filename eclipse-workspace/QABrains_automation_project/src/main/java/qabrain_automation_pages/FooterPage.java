package qabrain_automation_pages;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FooterPage {

	private final WebDriver driver;
    private final WebDriverWait wait;
    private final JavascriptExecutor js;

    private final By discussionLink = By.xpath("//a[text()='Discussion']");
    private final By webTestingLink = By.xpath("//a[text()='Web Testing']");
    private final By interviewQuestionsLink = By.xpath("//a[text()='Interview Questions']");
    private final By testingFrameworkLink = By.xpath("//a[text()='Testing Framework']");
    private final By seeMoreLink = By.xpath("//a[text()='See more']");
    private final By aboutUsLink = By.xpath("//a[text()='About Us']");
    private final By termsAndConditionsLink = By.xpath("//a[text()='Terms & Conditions']");
    private final By privacyPolicyLink = By.xpath("//a[text()='Privacy Policy']");
    private final By supportgmailcom=By.xpath("//a[@class='text-white border-b border-white hover:text-white']");
    private final By forsupporttitle= By.xpath("//p[@class='text-center text-sm text-white']");
    private final By LinkedlnLink= By.xpath("//*[@id='footer']/div[1]/div/div[4]/div[1]/a[1]");
    private final By facebookLink= By.xpath("//*[@id='footer']/div[1]/div/div[4]/div[1]/a[2]");
    private final By youtubeLink= By.xpath("//*[@id=\"footer\"]/div[1]/div/div[4]/div[1]/a[3]");
    
    public FooterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.js = (JavascriptExecutor) driver;
    }

    private void scrollToFooter() {
   // public void scrollGraduallyToBottom() {
        js.executeScript(
            "return new Promise((resolve) => {" +
            "  let totalHeight = 0;" +
            "  let distance = 400;" +
            "  let timer = setInterval(() => {" +
            "    let scrollHeight = document.body.scrollHeight;" +
            "    window.scrollBy(0, distance);" +
            "    totalHeight += distance;" +
            "    if (totalHeight >= document.body.scrollHeight) {" +
            "      clearInterval(timer);" +
            "      resolve();" +
            "    }" +
            "  }, 200);" +
            "});"
        );}
    /*{
        WebElement footer = wait.until(ExpectedConditions.presenceOfElementLocated(forsupporttitle));
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", footer);
        WebElement footerr = wait.until(ExpectedConditions.presenceOfElementLocated(forsupporttitle));
    }*/

    public String openInNewTabAndReturnUrl(By linkLocator) {
        scrollToFooter();
        scrollToFooter();
        scrollToFooter();
        String parentHandle = driver.getWindowHandle();
        Set<String> existingHandles = driver.getWindowHandles();

        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(linkLocator));
        link.click();

        wait.until(ExpectedConditions.numberOfWindowsToBe(existingHandles.size() + 1));

        String newTabHandle = null;
        for (String handle : driver.getWindowHandles()) {
            if (!existingHandles.contains(handle)) {
                newTabHandle = handle;
                break;
            }
        }

        if (newTabHandle == null) {
            throw new IllegalStateException("New browser tab did not open after clicking link.");
        }

        driver.switchTo().window(newTabHandle);
        wait.until(webDriver -> !webDriver.getCurrentUrl().equals("about:blank"));

        String openedUrl = driver.getCurrentUrl();

        driver.close();
        driver.switchTo().window(parentHandle);

        return openedUrl;
    }

    public String navigateToDiscussionAndReturnUrl() {
        return openInNewTabAndReturnUrl(discussionLink);
    }

    public String navigateToWebTestingAndReturnUrl() {
        return openInNewTabAndReturnUrl(webTestingLink);
    }

    public String navigateToInterviewQuestionsAndReturnUrl() {
        return openInNewTabAndReturnUrl(interviewQuestionsLink);
    }

    public String navigateToTestingFrameworkAndReturnUrl() {
        return openInNewTabAndReturnUrl(testingFrameworkLink);
    }

    public String navigateToSeeMoreAndReturnUrl() {
        return openInNewTabAndReturnUrl(seeMoreLink);
    }

    public String navigateToAboutUsAndReturnUrl() {
        return openInNewTabAndReturnUrl(aboutUsLink);
    }

    public String navigateToTermsAndConditionsAndReturnUrl() {
        return openInNewTabAndReturnUrl(termsAndConditionsLink);
    }

    public String navigateToPrivacyPolicyAndReturnUrl() {
        return openInNewTabAndReturnUrl(privacyPolicyLink);
    }

	public String navigateTosUpportgmailcomAndReturnUrl() {
		return openInNewTabAndReturnUrl(supportgmailcom);
	}
	public String navigateToLinkedLnAndReturnUrl() {
		return openInNewTabAndReturnUrl(LinkedlnLink);
	}public String navigateToFacebookAndReturnUrl() {
		return openInNewTabAndReturnUrl(facebookLink);
	}public String navigateToYouTubeAndReturnUrl() {
		return openInNewTabAndReturnUrl(youtubeLink);
	}
}

