package qabrain_automation_pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutInformationPage {

	private final By checkoutInformation=By.xpath("//h3[text()='Checkout: Your Information']");
	private final By cancelbtn=By.xpath("//span[text()='Cancel']");
	private final By EmailElement =By.xpath("//input[@type='text']");
	private static final String LOGGED_IN_USER_EMAIL = "test@qabrains.com";
	private final By firstNameInput = By.xpath("//*[@id=\"checkout-info\"]/div[1]/div[2]/input");
	private final By lastNameInput = By.xpath("//*[@id='checkout-info']/div[1]/div[3]/input");
	private final By zipcodeInput = By.xpath("//*[@id='checkout-info']/div[1]/div[4]/input");
	private final By continueBtn=By.xpath("//span[text()='Continue']");
	
	
	
	
	
	
	
	
	private WebDriverWait wait;
	private JavascriptExecutor js;
	private WebDriver driver;
	
    
    
	  public CheckoutInformationPage(WebDriver driver) {
			this.driver =driver;
			this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			this.js = (JavascriptExecutor) driver;
		}
		

	public boolean ischeckoutinformationPageDisplayed() {
		 return driver.findElement(checkoutInformation).isDisplayed();
	 }

	public void clickOnCncelBtn() {
		WebElement cancelbtnwebElement=  wait.until(ExpectedConditions.elementToBeClickable(cancelbtn));
 	    js.executeScript("arguments[0].click();",  cancelbtnwebElement);
	}

	private WebElement getEmailElement() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(EmailElement));
    }

    public String getDisplayedEmail() {
        WebElement emailField = getEmailElement();
        String value = emailField.getAttribute("value");
        return value != null ? value.trim() : "";
    }

    public boolean isEmailReadOnlyOrDisabled() {
        WebElement emailField = getEmailElement();

        if (!emailField.isEnabled()) {
            return true;
        }

        String readOnlyAttr = emailField.getAttribute("readonly");
        if (readOnlyAttr != null && (readOnlyAttr.equalsIgnoreCase("true") || readOnlyAttr.equalsIgnoreCase("readonly") || readOnlyAttr.isEmpty())) {
            return true;
        }

        String ariaReadOnly = emailField.getAttribute("aria-readonly");
        if ("true".equalsIgnoreCase(ariaReadOnly)) {
            return true;
        }

       
        String beforeValue = getDisplayedEmail();
        try {
            emailField.sendKeys("test_edit@example.com");
            emailField.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        } catch (Exception ignored) {
            return true;
        }
        String afterValue = getDisplayedEmail();
        return beforeValue.equals(afterValue);
    }
    public void ClickOnContinue() {
    	WebElement continuebtnwebElement=  wait.until(ExpectedConditions.elementToBeClickable(continueBtn));
 	    js.executeScript("arguments[0].click();",  continuebtnwebElement);
    }
    public void FilloutCOLoumns() {
    	driver.findElement(firstNameInput).clear();
    	driver.findElement(firstNameInput).sendKeys("Febin");
    	driver.findElement(lastNameInput).clear();
    	driver.findElement(lastNameInput).sendKeys("parammal");
    	driver.findElement(zipcodeInput).clear();
    	driver.findElement(zipcodeInput).sendKeys("676107");
    	WebElement continuebtnwebElement=  wait.until(ExpectedConditions.elementToBeClickable(continueBtn));
 	    js.executeScript("arguments[0].click();",  continuebtnwebElement);
    	
    }
}







