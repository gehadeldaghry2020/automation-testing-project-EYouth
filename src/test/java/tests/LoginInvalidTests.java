package tests;

import Pages.HomePage;
import Pages.SignInPage;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.DriverManager;

public class LoginInvalidTests {
    WebDriver driver;
    HomePage homePage;
    SignInPage signInPage ;

    @BeforeMethod
    public void setUp() {
        driver = DriverManager.getDriver();
        driver.get("https://eyouthlearning.com/");
        // init page objects
        homePage = new HomePage(driver);
        // wait for login header and click
        clickLoginHeader();
        signInPage = new SignInPage(driver);
    }

    @Test(description = "Test Case #5: Login with invalid credentials")
    @Description("Enter Invalid UserName, Enter Invalid Password , click on Sign in Button , Assert on the Message ")
    public void loginWithInvalidCredentials() {
        enterUsername("Gehadeldaghry2002");
        enterPassword("2212002");
        clickLoginButton();
        verifyErrorMessage("اسم المستخدم أو كلمة المرور غير صحيحة");
    }

    @Step("Click Login button in the header")
    public void clickLoginHeader() {
        homePage.clickLoginHeader();
    }

    @Step("Enter username: {username}")
    public void enterUsername(String username) {
        signInPage.enterUsername(username);
    }

    @Step("Enter password: {password}")
    public void enterPassword(String password) {
        signInPage.enterPassword(password);
    }

    @Step("Click Sign In button")
    public void clickLoginButton() {
        signInPage.clickLoginButton();
    }

    @Step("Verify error message is displayed: {expectedMessage}")
    public void verifyErrorMessage(String expectedMessage) {
        String actualMessage = signInPage.getErrorMessage();
        Assert.assertEquals(actualMessage, expectedMessage, "Error message for invalid credentials is not displayed as expected");
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
