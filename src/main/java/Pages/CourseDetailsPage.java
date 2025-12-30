package Pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CourseDetailsPage {
    WebDriver driver ;
    WebDriverWait wait ;

    public CourseDetailsPage (WebDriver driver)
    {
        this.driver = driver;
        this.wait = new WebDriverWait(this.driver, Duration.ofSeconds(10));
        PageFactory.initElements(this.driver, this);
    }

    @Step("Wait for 'About' section to be visible on the course details page")
    public boolean waitForAboutSection() {
        By aboutSectionLocator = By.xpath("//*[@id=\"root\"]/div/div[3]/div/div[2]/div/div[1]/div/div/section/h2[1]");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(aboutSectionLocator)).isDisplayed();
    }
}
