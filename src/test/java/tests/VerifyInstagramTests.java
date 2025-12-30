package tests;

import Pages.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import utils.DriverManager;
import io.qameta.allure.Step;
import io.qameta.allure.Description;

public class VerifyInstagramTests {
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
    @Description("Verify that clicking the instagram icon navigates to instagram.com")
    public void verifyInstagramLink() {
        // تسجيل الدخول
        login();

        String InstagramXPath = "//*[@id=\"root\"]/div/footer/div[1]/div[5]/div/div[4]/a";

        // انتظر ظهور الأيقونة
        socialPage.waitForSocialIcon(InstagramXPath);

        // انزل للعنصر واضغط عليه
        socialPage.scrollToElement(InstagramXPath);
        socialPage.clickSocialIcon(InstagramXPath);

        // تحقق من URL
        verifyInstagramUrl();
    }

    @Step("Verify current URL contains 'instagram.com'")
    public void verifyInstagramUrl() {
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("instagram.com"), "URL does not contain instagram.com");
        driver.get("https://eyouthlearning.com/");
    }

    @AfterMethod
    @Step("Close browser")
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
