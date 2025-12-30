package Pages;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.Map;

public class SignUpPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public SignUpPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /* ----------------------------------------------Locators -------------------------------------------------- */
    private final By fullNameField = By.xpath("//*[@id=\"name\"]");
    private final By usernameField = By.xpath("//*[@id=\"username\"]");
    private final By countryDropdown = By.xpath("//*[@id=\"country-select\"]");
    private final By genderDropdown = By.xpath("//*[@id=\"gender-select\"]");
    private final By governorateDropdown = By.xpath("//*[@id=\"government-select\"]");
    private final By emailField = By.xpath("//*[@id=\"email\"]");
    private final By phoneField = By.xpath("//*[@id=\"phone_number\"]");
    private final By passwordField = By.xpath("//*[@id=\"password\"]");
    private final By confirmPasswordField = By.xpath("//*[@id=\"confirmPassword\"]");
    private final By createAccountBtn =
            By.xpath("//*[@id=\"root\"]/div/div[3]/div/div/div[1]/div/div[2]/form/div[7]/button");
    private final By usernameError = By.xpath("//*[@id=\"username-helper-text\"]");

    /* ----------------------------------------------Steps ----------------------------------------------------- */

    @Step("Enter full name: {fullName}")
    public void enterFullName(String fullName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(fullNameField))
                .sendKeys(fullName);
    }

    @Step("Leave username field empty")
    public void leaveUsernameEmpty() {
        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(usernameField)
        );
        username.clear(); // clear the userName Filed
    }

    @Step("Select country by name")
    public void selectCountry(String countryName) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(countryDropdown));
        dropdown.click();

        // اختر الاختيار حسب النص
        By countryOption = By.xpath("//li[normalize-space()='" + countryName + "']");
        wait.until(ExpectedConditions.elementToBeClickable(countryOption)).click();
    }

    @Step("Select gender: {gender}")
    public void selectGender(String gender) {

        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(genderDropdown));
        dropdown.click();

        // اختر الخيار حسب النص
        By genderOption = By.xpath("//li[normalize-space()='" + gender + "']");
        wait.until(ExpectedConditions.elementToBeClickable(genderOption)).click();
    }

    @Step("Select governorate: {governorate}")
    public void selectGovernorate(String governorate) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(governorateDropdown));
        dropdown.click();

        // اختر الخيار حسب النص
        By govOption = By.xpath("//li[normalize-space()='" + governorate + "']");
        wait.until(ExpectedConditions.elementToBeClickable(govOption)).click();
    }

    @Step("Enter email: {email}")
    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField))
                .sendKeys(email);
    }

    @Step("Enter phone number: {phone}")
    public void enterPhone(String phone) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(phoneField))
                .sendKeys(phone);
    }

    @Step("Enter password")
    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField))
                .sendKeys(password);
    }

    @Step("Enter confirm password")
    public void enterConfirmPassword(String confirmPassword) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPasswordField))
                .sendKeys(confirmPassword);
    }

    @Step("Click Create Account button")
    public void clickCreateAccount() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(createAccountBtn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
    }

    @Step("Get username validation message")
    public String getUsernameErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(usernameError)).getText();
    }
    /* --------------------------------------Business Flow (Data Driven) --------------------------------- */

    @Step("Fill signup form without username using test data")
    public void fillFormWithoutUsername(Map<String, String> data) {

        enterFullName(data.get("fullName"));
        leaveUsernameEmpty();
        selectCountry("مصر");
        selectGender(data.get("gender"));
        selectGovernorate(data.get("governorate"));
        enterEmail(data.get("email"));
        enterPhone(data.get("phone"));
        enterPassword(data.get("password"));
        enterConfirmPassword(data.get("confirmPassword"));

        clickCreateAccount();
    }
}
