package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class GroupsPage extends BasePage {
    private final By menuItem = By.xpath("//li[contains(@class,'menu-item')][normalize-space()='Tələbə Qrupları']");
    private final By heading = By.xpath("//h1[normalize-space()='Tələbə Qrupları']");
    private final By createBtn = By.cssSelector("button[class*='createBtn']");
    private final By categoryCombo = By.cssSelector("button[aria-labelledby='groups-search-type-label']");
    private final By comboOptions = By.cssSelector("[role='option']");

    private final By modal = By.cssSelector(".parabola-popup__modal");
    private final By modalInput = By.cssSelector(".parabola-popup__input");
    private final By okBtn = By.cssSelector(".parabola-popup__ok");
    private final By cancelBtn = By.cssSelector(".parabola-popup__btn-secondary");

    private final By totalCounter = By.xpath("//p[contains(@class,'_count_') and contains(.,'Cəmi')]");

    public GroupsPage(WebDriver driver) {
        super(driver);
    }

    public void openFromMenu() {
        click(menuItem);
    }

    public boolean isHeadingDisplayed() {
        return isDisplayed(heading);
    }

    public boolean areMainControlsDisplayed() {
        return isDisplayed(createBtn) && isDisplayed(categoryCombo);
    }

    public boolean isMenuItemPresent() {
        return !driver.findElements(menuItem).isEmpty();
    }

    public void clickCreate() {
        click(createBtn);
    }

    public boolean isModalOpen() {
        return isDisplayed(modal);
    }

    public boolean isModalClosed() {
        try {
            return wait.until(ExpectedConditions.invisibilityOfElementLocated(modal));
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void enterName(String name) {
        if (!name.isEmpty()) type(modalInput, name);
    }

    public void clickOk() {
        click(okBtn);
    }

    public void clickCancel() {
        click(cancelBtn);
    }

    public boolean isTextOnPage(String text) {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//*[contains(normalize-space(.),'" + text + "')]")));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void openCategoryCombo() {
        click(categoryCombo);
    }

    public int categoryOptionsCount() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(comboOptions));
        } catch (TimeoutException e) {
            return 0;
        }
        return driver.findElements(comboOptions).size();
    }

    public boolean isSuccessPopupShown() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(normalize-space(.),'Qrup uğurla yaradıldı')]")));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void closeSuccessPopup() {
        click(By.xpath("//button[normalize-space()='Bağla']"));
    }

    public int getTotalGroupCount() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(totalCounter)).getText();
        Matcher m = Pattern.compile("Cəmi\\s+(\\d+)\\s+qrup").matcher(text);
        if (!m.find()) {
            throw new IllegalStateException("Sayğac mətni gözlənilən formatda deyil: " + text);
        }
        return Integer.parseInt(m.group(1));
    }
}