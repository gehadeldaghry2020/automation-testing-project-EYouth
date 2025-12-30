package tests;

import Pages.CartPage;
import Pages.CoursesPage;
import Pages.HomePage;
import Pages.SignInPage;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.Story;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;
import utils.DriverManager;

import java.time.Duration;

public class VerifyCourseCardsUITests {

    WebDriver driver;
    WebDriverWait wait;
    HomePage homePage;
    SignInPage signInPage;
    CoursesPage coursesPage;
    CartPage cartPage;

    String username = "GehadEldaghry";
    String password = "G20202002@";

    @Test
    @Description("Test Case #11: Verify first course card UI contains image, title, instructor name, and subscribe button")
    @Story("Course Cards UI Verification")
    public void setUp() {
        openBrowserAndInitPages();
        login();
        navigateToCourses();
        verifyFirstCourseCardUI();
    }

    @Step("Open browser and initialize pages")
    public void openBrowserAndInitPages() {
        driver = DriverManager.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get("https://eyouthlearning.com/");

        signInPage = new SignInPage(driver);
        homePage = new HomePage(driver);
        coursesPage = new CoursesPage(driver);
        cartPage = new CartPage(driver);
    }

    @Step("Login with username: {username}")
    public void login() {
        homePage.clickLoginHeader();
        signInPage.enterUsername(username);
        signInPage.enterPassword(password);
        signInPage.clickLoginButton();
        cartPage.waitForLoginSuccess();
    }

    @Step("Navigate to Courses page")
    public void navigateToCourses() {
        homePage.clickTrainingCoursesMenu();
        homePage.clickAllCourses();
    }

    @Step("Verify the first course card UI elements")
    @Description("Assert that the first course card contains image, title, instructor name, and subscribe button")
    public void verifyFirstCourseCardUI() {

        // انتظار ظهور الكارد الأول فقط
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@id=\"coursesbody\"]/div/div[1]")
        ));

        WebElement firstCourseCard =
                driver.findElement(By.xpath("//*[@id=\"coursesbody\"]/div/div[1]"));

        // Assert: صورة الكورس
        Assert.assertTrue(
                firstCourseCard.findElement(
                        By.xpath("//*[@id=\"coursesbody\"]/div/div[1]/div[1]")).isDisplayed(),
                "Course image is missing"
        );

        // Assert: عنوان الكورس
        Assert.assertTrue(
                firstCourseCard.findElement(
                        By.xpath("//*[@id=\"coursesbody\"]/div/div[1]/div[2]/strong/p")).isDisplayed(),
                "Course title is missing"
        );

        // Assert: اسم المدرس
        Assert.assertTrue(
                firstCourseCard.findElement(
                        By.xpath("//*[@id=\"coursesbody\"]/div/div[1]/div[2]/span/strong")).isDisplayed(),
                "Instructor name is missing"
        );

        // Assert: زر الاشتراك
        Assert.assertTrue(
                firstCourseCard.findElement(
                        By.xpath("//*[@id=\"coursesbody\"]/div/div[1]/div[3]/div[2]/button")).isDisplayed(),
                "Subscribe button is missing"
        );
    }

    @AfterTest
    @Step("Close browser")
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
