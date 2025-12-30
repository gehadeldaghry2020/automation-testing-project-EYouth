package Pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartPage {
    /* -------------------------------------------Locators------------------------------------------------------ */
    private final By subscriptionButtonLocator  =
            By.xpath("//*[@id=\"coursesbody\"]/div/div[1]/div[3]/div[2]/button");
    private final By cartCourseNameLocator =
            By.xpath("//*[@id=\"root\"]/main/div/div/div/section/div/div/div[1]/div/div[2]/div[2]/h5");
    /* -------------------------------------------------------------------------------------------------------- */

    WebDriver driver;
    WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // استنى اتأكد انك سجلت دخول صج
    @Step("Waiting for successful login by verifying home page URL")
    public void waitForLoginSuccess() {
        wait.until(ExpectedConditions.urlToBe("https://eyouthlearning.com/"));
    }

    @Step("Click on subscription button in the cart page")
    public void ClickSubscriptionBtn()
    {
        wait.until(ExpectedConditions.elementToBeClickable(subscriptionButtonLocator))
                .click();
    }

    @Step("Retrieve course name from cart page, expected course: {expectedCourseName}")
    public String getCourseNameInCart(String expectedCourseName) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                cartCourseNameLocator
        )).getText().trim();
    }

    @Step("Wait for the cart page to finish loading and navigate to payment page")
    public void waitForCartLoading() {
        wait.until(ExpectedConditions.urlToBe("https://apps.experience.eyouthlearning.com/payment"));
    }

}
