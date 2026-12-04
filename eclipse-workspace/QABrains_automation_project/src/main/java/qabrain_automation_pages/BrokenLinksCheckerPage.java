package qabrain_automation_pages;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BrokenLinksCheckerPage {
	private final WebDriver driver;
    private final WebDriverWait wait;

    public BrokenLinksCheckerPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public List<String> verifyAllLinksOnPage() {
        List<WebElement> linkElements = driver.findElements(By.tagName("a"));
        List<String> brokenLinks = new ArrayList<>();

        System.out.println("Total links found on page: " + linkElements.size());

        for (WebElement element : linkElements) {
            String url = element.getAttribute("href");

            if (url == null || url.trim().isEmpty() || url.startsWith("javascript") || url.startsWith("mailto:") || url.startsWith("tel:")) {
                continue;
            }

            try {
                HttpURLConnection connection = (HttpURLConnection) (new URL(url).openConnection());
                connection.setRequestMethod("HEAD"); // HEAD is faster as it fetches headers only
                connection.setConnectTimeout(5000);
                connection.setReadTimeout(5000);
                connection.connect();

                int responseCode = connection.getResponseCode();

                // Handle HTTP redirects (3xx) to get final target status if needed
                if (responseCode >= 400) {
                    String errorLog = "Broken Link: " + url + " | Status Code: " + responseCode;
                    System.err.println(errorLog);
                    brokenLinks.add(errorLog);
                } else {
                    System.out.println("Valid Link (" + responseCode + "): " + url);
                }
            } catch (Exception e) {
                String exceptionLog = "Failed to connect to URL: " + url + " | Exception: " + e.getMessage();
                System.err.println(exceptionLog);
                brokenLinks.add(exceptionLog);
            }
        }
        return brokenLinks;
    }
}
