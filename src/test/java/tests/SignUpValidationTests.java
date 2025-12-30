package tests;

import Pages.HomePage;
import Pages.SignUpPage;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import utils.DriverManager;
import utils.JsonUtils;
import java.util.Map;

public class SignUpValidationTests {
    WebDriver driver;
    HomePage homePage;
    SignUpPage signUpPage;

    @BeforeMethod
    public void setUp() {
        driver = DriverManager.getDriver();
        driver.get("https://eyouthlearning.com/");
        homePage = new HomePage(driver);
    }

    @Test(description = "Test Case #4 :Register with empty username field")
    @Description("""
        Open website
        Click 'انضم لنا'
        Choose 'انضم لنا كطالب'
        Fill all fields except username
        Verify validation message is displayed
        """)
    public void registerWithEmptyUsername() {
        clickJoinUs();
        selectJoinAsStudent();
        openSignUpPage();
        fillFormWithoutUsername();
        verifyUsernameValidationMessage("اسم المستخدم مطلوب");
    }

    @Step("Click 'انضم لنا' button")
    public void clickJoinUs() {
        homePage.clickJoinUs();
    }

    @Step("Select 'انضم لنا كطالب' option")
    public void selectJoinAsStudent() {
        homePage.joinAsStudentOption();
    }

    @Step("Open SignUp page")
    public void openSignUpPage() {
        signUpPage = new SignUpPage(driver);
        driver.get("https://eyouthlearning.com/signup");
    }

    @Step("Fill the registration form without username using JSON data")
    public void fillFormWithoutUsername() {
        Map<String, Map<String, String>> data = JsonUtils.readJson("src/test/resources/registrationData.json");
        Map<String, String> emptyUsernameData = data.get("emptyUsername");
        signUpPage.fillFormWithoutUsername(emptyUsernameData);
    }

    @Step("Verify username validation message: '{expectedMessage}'")
    public void verifyUsernameValidationMessage(String expectedMessage) {
        String actualMessage = signUpPage.getUsernameErrorMessage();
        Assert.assertEquals(actualMessage, expectedMessage, "Username validation message is not as expected");
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
