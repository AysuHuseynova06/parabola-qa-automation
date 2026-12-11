package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends BasePage {
    private static final String LOGIN_URL = "https://test.parabola.az/login";

    private final By email = By.id("login-email");
    private final By password = By.id("login-password");
    private final By submit = By.cssSelector("button.btn-submit");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void openPage() {
        open(LOGIN_URL);
        visible(email);
    }

    public void login(String emailValue, String passwordValue) {
        if (!emailValue.isEmpty()) type(email, emailValue);
        if (!passwordValue.isEmpty()) type(password, passwordValue);
        click(submit);
    }

    public boolean isLoggedIn() {
        try {
            wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isStillOnLogin() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));
            return false;
        } catch (TimeoutException e) {
            return isDisplayed(email);
        }
    }
}