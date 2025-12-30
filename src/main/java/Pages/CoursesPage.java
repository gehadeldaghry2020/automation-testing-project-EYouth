package Pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import io.qameta.allure.Step;

public class CoursesPage {

    WebDriver driver;
    WebDriverWait wait;

    public CoursesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Step("Click first course safely")
    public void clickFirstCourse() {
        By firstCourse = By.xpath("//div[@id='coursesbody']//strong/p");

        WebElement course = wait.until(
                ExpectedConditions.elementToBeClickable(firstCourse)
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", course);

        course.click();
    }
}
