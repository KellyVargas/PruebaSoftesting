package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class RegistrationPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By firstNameInput = By.id("firstName");
    private final By lastNameInput = By.cssSelector("input[placeholder='Enter last name']");
    private final By phoneInput = By.cssSelector("input[placeholder='Enter phone number']");
    private final By countrySelect = By.id("countries_dropdown_menu");
    private final By emailInput = By.id("emailAddress");
    private final By passwordInput = By.name("password");
    private final By termsCheckbox = By.xpath("//input[@id='exampleCheck1']");
    private final By submitButton = By.cssSelector("button.btn-primary[type='submit']");
    private final By successAlert = By.id("registerBtn");
    private final By message = By.id("message");

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterFirstName(String firstName) {
        wait.until(ExpectedConditions.presenceOfElementLocated(firstNameInput)).sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        wait.until(ExpectedConditions.presenceOfElementLocated(lastNameInput)).sendKeys(lastName);
    }

    public void enterPhoneNumber(String phone) {
        wait.until(ExpectedConditions.presenceOfElementLocated(phoneInput)).sendKeys(phone);
    }

    public void enterEmail(String email) {
        wait.until(ExpectedConditions.presenceOfElementLocated(emailInput)).sendKeys(email);
    }

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.presenceOfElementLocated(passwordInput)).sendKeys(password);
    }

    public void selectCountry(String countryName) {
        WebElement selectElement = wait.until(ExpectedConditions.presenceOfElementLocated(countrySelect));
        Select select = new Select(selectElement);
        select.selectByVisibleText(countryName);
    }

    public void clickRegister() {
        wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
    }

    public void getMessage() throws InterruptedException {
        WebElement msgElement = wait.until(ExpectedConditions.visibilityOfElementLocated(message));
        String texto = msgElement.getText();
        System.out.println("Mensaje exitoso: " + texto);
        Thread.sleep(2000);
        driver.quit();
    }
}
