package Pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class HomePage {
    WebDriver driver ;
    WebDriverWait wait ;
    //Default Constructors
    public HomePage(WebDriver driver)
    {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /* ------------------------------------------------//Locators---------------------------------------------- */
    @FindBy(xpath ="//*[@id=\"highlights-demo\"]")
    WebElement searchInput;
    @FindBy(xpath = "//*[@id=\"root\"]/div/div[2]/div/div[2]/div/div/div/div[2]/button/a")
    WebElement searchButton;
    @FindBy(xpath = "//*[@id=\"root\"]/div/div[2]/div/div[1]/ul/div[1]/div/a")
    WebElement trainingCoursesMenu;
    @FindBy(xpath = "//*[@id=\"coursesbody\"]/div")
    WebElement allCoursesLink ;
    private By joinUsButtonLocator = By.xpath("//*[@id=\"root\"]/div/div[2]/div/div[3]/div[2]/button");
    private By joinAsStudentLocator = By.xpath("/html/body/div[2]/div[3]/div/div[2]/a[1]/div");
    private final By loginButtonHeader = By.xpath("//*[@id=\"root\"]/div/div[2]/div/div[3]/button");

    /* ----------------------------------------------Test Case #1-------------------------------------------------- */

    @Step("Test Case #1: Enter search keyword '{keyword}' in search input")
    public void enterSearchKeyword(String keyword) {
        wait.until(ExpectedConditions.visibilityOf(searchInput));
        searchInput.clear();
        searchInput.sendKeys(keyword);
    }

    @Step("Select the first suggestion from search suggestions")
    public void selectFirstSuggestion() {
        By suggestionsItems = By.xpath("//ul[contains(@class,'MuiAutocomplete-listbox')]//li");

        // استنى ظهور كل العناصر في قائمة الاقتراحات
        List<WebElement> suggestions = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(suggestionsItems)
        );
        // لو الاقتراحات موجودة، اضغط على أول عنصر
        if (!suggestions.isEmpty()) {
            suggestions.get(0).click();
        }
    }

    @Step("Click on search button")
    public void clickSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }

    @Step("Wait for course title to be visible and retrieve it")
    public String waitAndGetCourseTitle() {
        By courseTitleLocator =
                By.xpath("//*[@id=\"root\"]/div/div[3]/div/div[1]/div[1]/h1");

        WebElement titleElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(courseTitleLocator)
        );

        wait.until(driver -> !titleElement.getText().trim().isEmpty());
        return titleElement.getText();
    }

    /* ------------------------------------------------Test Case #2-------------------------------------------------*/

    @Step("Open training courses menu")
    public void clickTrainingCoursesMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(trainingCoursesMenu)).click();
    }

    @Step("Click on 'All Courses' link")
    public void clickAllCourses() {
        wait.until(ExpectedConditions.elementToBeClickable(allCoursesLink)).click();
    }

    /* ----------------------------------------------Test Case #3-------------------------------------------------- */

    @Step("Get 'Join as Student' option element")
    public WebElement joinAsStudentOption() {
        return driver.findElement(joinAsStudentLocator);
    }

    @Step("Click on 'Join Us' button")
    public void clickJoinUs() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(joinUsButtonLocator)).click();
    }

    @Step("Click on 'Join as Student' option")
    public void clickJoinAsStudent() {
        joinAsStudentOption().click();
    }

    /* ----------------------------------------------Test Case #5-------------------------------------------------- */

    @Step("Click Login button in the header")
    public void clickLoginHeader() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(loginButtonHeader));

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }

    /* --------------------------------------------------------- -------------------------------------------------- */


}
