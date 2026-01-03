package tests;

import Pages.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import utils.DriverManager;
import io.qameta.allure.Step;
import io.qameta.allure.Description;

import java.time.Duration;

public class VerifyFacebookTests {
    WebDriver driver;
    HomePage homePage;
    SignInPage signInPage;
    SocialMediaPages socialPage;

    // بيانات الدخول
    String username = "GehadEldaghry";
    String password = "G20202002@";

    @BeforeMethod
    @Step("Open browser, go to website, initialize pages and login")
    public void setUp() {
        driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        driver.get("https://eyouthlearning.com/");

        // تهيئة الصفحات
        signInPage = new SignInPage(driver);
        homePage = new HomePage(driver);
        socialPage = new SocialMediaPages(driver);
    }
    @Step("Login with username: {username}")
    public void login() {
        homePage.clickLoginHeader();
        signInPage.enterUsername(username);
        signInPage.enterPassword(password);
        signInPage.clickLoginButton();

    }
    @Test
    @Description("Verify that clicking the Facebook icon navigates to facebook.com")
     public void verifyFacebookLink() {
         // تسجيل الدخول
         login();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

        String facebookXPath = "//*[@id=\"root\"]/div/footer/div[1]/div[5]/div/div[1]/a";

        // انتظر ظهور الأيقونة
        socialPage.waitForSocialIcon(facebookXPath);

        // انزل للعنصر واضغط عليه
        socialPage.scrollToElement(facebookXPath);
        socialPage.clickSocialIcon(facebookXPath);

        // تحقق من URL
        verifyFacebookUrl();
    }

    @Step("Verify current URL contains 'facebook.com'")
    public void verifyFacebookUrl() {
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("facebook.com"), "URL does not contain facebook.com");
        driver.get("https://eyouthlearning.com/");
    }


    @AfterMethod
    @Step("Close browser")
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
