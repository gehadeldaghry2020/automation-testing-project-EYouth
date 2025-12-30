package tests;

import Pages.CartPage;
import Pages.CoursesPage;
import Pages.HomePage;
import Pages.SignInPage;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import utils.DriverManager;

public class SubscribeCourseTests {
    WebDriver driver;
    HomePage homePage;
    SignInPage signInPage;
    CoursesPage coursesPage;
    CartPage cartPage;

    // Hardcoded credentials
    String username = "GehadEldaghry";
    String password = "G20202002@";

    String expectedCourseName = "Banking Risk Management Basics | أساسيات إدارة المخاطر المصرفية";
    @Test
    @Description("Test Case #7: Subscribe to a specific course and verify it appears in the cart")
    @Story("Subscribe Course")
    public void setUp() {
        openBrowserAndInitPages();
        login();
        navigateToCourses();
        clickSubscribeAndWaitCart();
        verifyCourseInCart();
    }

    @Step("Open browser and initialize pages")
    public void openBrowserAndInitPages() {
        driver = DriverManager.getDriver();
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

    @Step("Click Subscribe button and wait for cart page")
    public void clickSubscribeAndWaitCart() {
        cartPage.ClickSubscriptionBtn();
        cartPage.waitForCartLoading();
    }

    @Step("Verify that course appears in cart")
    public void verifyCourseInCart() {
        String actualCourseName = cartPage.getCourseNameInCart(expectedCourseName);
        Assert.assertEquals(actualCourseName, expectedCourseName, "Course name in cart is incorrect");
    }

    @AfterClass
    @Step("Close browser")
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
