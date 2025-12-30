package tests;

import Pages.HomePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.DriverManager;
import java.time.Duration;
import io.qameta.allure.Step;
import io.qameta.allure.Description;

public class SearchTests {

    WebDriver driver;
    HomePage homePage;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        driver = DriverManager.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://eyouthlearning.com/");
        homePage = new HomePage(driver);
    }

    @Test(description = "Test Case #1: Search Test Case: Verify searching with valid keyword")
    @Description("Enter a valid search keyword, select suggestion, click search, and verify course title")
    public void searchWithValidKeyword() {
        enterSearchKeyword("كيف تنضم إلى البنك");
        selectFirstSuggestion();
        clickSearchButton();
        verifyCourseTitle("كيف تنضم إلى البنك");
    }

    @Step("Enter search keyword: '{keyword}'")
    public void enterSearchKeyword(String keyword) {
        homePage.enterSearchKeyword(keyword);
    }

    @Step("Select the first suggestion from the dropdown if available")
    public void selectFirstSuggestion() {
        homePage.selectFirstSuggestion();
    }

    @Step("Click on search button")
    public void clickSearchButton() {
        homePage.clickSearch();
    }

    @Step("Verify the course title contains the keyword: '{keyword}'")
    public void verifyCourseTitle(String keyword) {
        String actualTitle = homePage.waitAndGetCourseTitle();
        Assert.assertTrue(
                actualTitle.contains("تنضم") || actualTitle.contains("البنك"),
                "Course title does not match the search keyword"
        );
    }

    @AfterTest
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
