package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class JoinGroupPage extends BasePage {
    private final By anyMenuItem = By.xpath("//li[contains(@class,'menu-item')]");
    private final By menuItem = By.xpath("//li[contains(@class,'menu-item')][normalize-space()='Qrupa Üzv Ol']");
    private final By codeInput = By.cssSelector("input.join-group-code-input");
    private final By sendBtn = By.cssSelector("button.join-group-submit-btn");

    private final By popupMessage = By.cssSelector("p.parabola-popup__message-text");
    private final By popupCloseBtn = By.xpath("//div[contains(@class,'parabola-popup')]//button[normalize-space()='Bağla']");

    public JoinGroupPage(WebDriver driver) {
        super(driver);
    }

    public void openFromMenu() {
        click(menuItem);
    }

    public boolean isMenuItemPresent() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(anyMenuItem));
        } catch (TimeoutException ignored) { }
        return !driver.findElements(menuItem).isEmpty();
    }

    public boolean areControlsDisplayed() {
        return isDisplayed(codeInput) && isDisplayed(sendBtn);
    }

    public void typeCode(String code) {
        type(codeInput, code);
    }

    public String getCodeValue() {
        return visible(codeInput).getAttribute("value");
    }

    public void clickSend() {
        click(sendBtn);
    }

    public String getPopupMessage() {
        try {
            return visible(popupMessage).getText().trim();
        } catch (TimeoutException e) {
            return "";
        }
    }

    public void closePopup() {
        click(popupCloseBtn);
    }
}