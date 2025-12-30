package Pages;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SignInPage {
    WebDriver driver ;
    WebDriverWait wait ;

    public SignInPage (WebDriver driver)
    {
        this.driver = driver ;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /* ----------------------------------------------Locators -------------------------------------------------- */
    private final By UserNameFiled = By.xpath("//*[@id=\"username\"]");
    private final By PasswordField = By.xpath("//*[@id=\"password\"]");
    private final By ButtonToLogin = By.xpath("//*[@id=\"root\"]/div/div[3]/div/div/div[1]/div/div[3]/form/div[3]/button");
    private final By ErrorMessage = By.xpath("//*[@id=\"root\"]/div/div[3]/div/div/div[1]/div/div[3]/form/div[3]/div/div[2]");
    private final By UserNameErrorMessage = By.xpath("//*[@id=\"username-helper-text\"]");
    private final By PasswordErrorMessage = By.xpath("//*[@id=\"password-helper-text\"]");

    /* ----------------------------------------------Steps ----------------------------------------------------- */

    @Step("Enter username: {username}")
    public void enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(UserNameFiled)).sendKeys(username);
    }

    @Step("Enter password")
    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(PasswordField)).sendKeys(password);
    }

    @Step("Click Login button")
    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(ButtonToLogin)).click();
    }

    @Step("Get login error message text")
    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(ErrorMessage)).getText();
    }

    /* ------------------------------------Test Case #6: Login with empty fields------------------------------- */

    @Step("Get UserName error message text")
    public String getUserNameErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(UserNameErrorMessage)).getText();
    }

    @Step("Get Password error message text")
    public String getPasswordErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(PasswordErrorMessage)).getText();
    }
}
