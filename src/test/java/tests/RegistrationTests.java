package tests;
import Pages.HomePage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.DriverManager;
import io.qameta.allure.Step;
import io.qameta.allure.Description;

public class RegistrationTests {
    WebDriver driver;
    HomePage homePage;

    @BeforeMethod
    public void setUp() {
        driver = DriverManager.getDriver();
        driver.get("https://eyouthlearning.com/");
        homePage = new HomePage(driver);
    }

    @Test(description = "Test Case #3 :Verify opening registration page via Join Us -> Join as Student")
    @Description("Click 'انضم لنا', then select 'انضم كطالب', and verify that the page URL contains /signup")
    public void openRegistrationPage() {
        clickJoinUs();
        clickJoinAsStudent();
        verifySignUpPage();
    }

    @Step("Click on 'انضم لنا' button")
    public void clickJoinUs() {
        homePage.clickJoinUs();
    }

    @Step("Select 'انضم كطالب' option")
    public void clickJoinAsStudent() {
        homePage.clickJoinAsStudent();
    }

    @Step("Verify the current URL contains '/signup'")
    public void verifySignUpPage() {
        String currentURL = driver.getCurrentUrl();
        Assert.assertTrue(currentURL.contains("/signup"),
                "Current URL does not contain '/signup'. Actual URL: " + currentURL);
    }
    @AfterTest
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
