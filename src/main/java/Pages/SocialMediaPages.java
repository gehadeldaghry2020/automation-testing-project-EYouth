package Pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SocialMediaPages {
    WebDriver driver;

    // Constructor
    public SocialMediaPages(WebDriver driver) {
        this.driver = driver;
    }

    // ميثود علشان اروح لنهاية الصفحة
    @Step("Scroll to the bottom of the page")
    public void scrollToBottom() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        long scrollStep = 500;
        long delay = 1000;

        long lastHeight = ((Number) js.executeScript("return document.body.scrollHeight")).longValue();

        while (true) {
            js.executeScript("window.scrollBy(0, arguments[0]);", scrollStep);

            try {
                Thread.sleep(delay);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            long newHeight = ((Number) js.executeScript("return document.body.scrollHeight")).longValue();

            // لو مفيش ارتفاع جديد، يبقى وصلنا للنهاية
            if (newHeight == lastHeight) {
                break;
            }
            lastHeight = newHeight;
        }
    }


   public void scrollToElement(String xpath) {
       WebElement element = driver.findElement(By.xpath(xpath));
       ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
   }

    public void clickElement(String xpath) {
        WebElement element = driver.findElement(By.xpath(xpath));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }



    @Step("Click on social media icon with xpath: {xpath}")
    public void clickSocialIcon(String xpath) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        WebElement icon = driver.findElement(By.xpath(xpath));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", icon);
        wait.until(ExpectedConditions.elementToBeClickable(icon));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", icon);
    }

    @Step("Wait for social media icon with xpath: {iconXPath} to be visible")
    public void waitForSocialIcon(String iconXPath) {
        By iconLocator = By.xpath(iconXPath);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOfElementLocated(iconLocator));
    }

}
