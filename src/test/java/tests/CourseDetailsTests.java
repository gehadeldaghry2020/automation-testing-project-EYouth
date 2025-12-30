package tests;
import Pages.CourseDetailsPage;
import Pages.CoursesPage;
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

public class CourseDetailsTests {

    WebDriver driver;
    HomePage homePage;
    WebDriverWait wait;

    @BeforeMethod
    @Step("Open browser and navigate to EYOUTH website")
    public void setUp() {
        driver = DriverManager.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.get("https://eyouthlearning.com/");
        homePage = new HomePage(driver);
    }

    @Test(description = "Test Case #2: Open course details")
    @Description("From the Courses page, open any course and verify 'حول الدورة التدريبية' section is displayed")
    public void openCourseDetailsTest() {

        CourseDetailsPage courseDetailsPage = new CourseDetailsPage(driver);
        CoursesPage coursesPage = new CoursesPage(driver);

        clickTrainingCoursesMenu();
        clickAllCourses();
        clickFirstCourse(coursesPage);
        verifyAboutSectionDisplayed(courseDetailsPage);
    }

    @Step("Click on 'Training Courses' menu")
    public void clickTrainingCoursesMenu() {
        homePage.clickTrainingCoursesMenu();
    }

    @Step("Click on 'All Courses'")
    public void clickAllCourses() {
        homePage.clickAllCourses();
    }

    @Step("Click on first course")
    public void clickFirstCourse(CoursesPage coursesPage) {
        coursesPage.clickFirstCourse();
    }

    @Step("Verify 'حول الدورة التدريبية' section is displayed")
    public void verifyAboutSectionDisplayed(CourseDetailsPage courseDetailsPage) {
        Assert.assertTrue(
                courseDetailsPage.waitForAboutSection(),
                "'حول الدورة التدريبية' section is not displayed"
        );
    }

    @AfterTest
    @Step("Close browser")
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
