package tests;

import Pages.HomePage;
import Pages.SignInPage;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.DriverManager;

public class LoginWithEmptyFieldsTests {
    WebDriver driver;
    HomePage homePage;
    SignInPage signInPage ;

    @BeforeMethod
    public void setUp() {
        driver = DriverManager.getDriver();
        driver.get("https://eyouthlearning.com/");
        homePage = new HomePage(driver);
        clickLoginHeader();
        signInPage = new SignInPage(driver);
    }

    @Test(description = "Test Case #6: Login with empty fields")
    @Description("Enter Empty UserName, Enter Empty Password , click on Sign in Button , Assert on the Message")
    public void loginWithEmptyCredentials() {
        enterUsername("");
        enterPassword("");
        clickLoginButton();
        verifyUserNameErrorMessage("اسم المستخدم مطلوب");
        verifyPasswordErrorMessage("اسم المستخدم مطلوب");
    }

    @Step("Click Login button in the header")
    public void clickLoginHeader() {
        homePage.clickLoginHeader();
    }

    @Step("Enter username: '{username}'")
    public void enterUsername(String username) {
        signInPage.enterUsername(username);
    }

    @Step("Enter password: '{password}'")
    public void enterPassword(String password) {
        signInPage.enterPassword(password);
    }

    @Step("Click Sign In button")
    public void clickLoginButton() {
        signInPage.clickLoginButton();
    }

    @Step("Verify username error message is displayed: '{expectedMessage}'")
    public void verifyUserNameErrorMessage(String expectedMessage) {
        String actualMessage = signInPage.getUserNameErrorMessage();
        Assert.assertEquals(actualMessage, expectedMessage, "Error message for empty username is not displayed as expected");
    }

    @Step("Verify password error message is displayed: '{expectedMessage}'")
    public void verifyPasswordErrorMessage(String expectedMessage) {
        String actualMessage = signInPage.getPasswordErrorMessage();
        Assert.assertEquals(actualMessage, expectedMessage, "Error message for empty password is not displayed as expected");
    }

    @AfterTest
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
