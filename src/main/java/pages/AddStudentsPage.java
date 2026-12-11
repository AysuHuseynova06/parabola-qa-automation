package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class AddStudentsPage extends BasePage {
    private final By openBtn = By.cssSelector("button[title='Mövcud öz qrupunuza email ilə tələbə əlavə et']");
    private final By modal = By.cssSelector("div[role='dialog'][aria-labelledby='add-students-to-group-title']");
    private final By groupSelect = By.id("add-students-group");
    private final By emailsInput = By.id("add-students-emails");
    private final By cancelBtn = By.xpath("//div[@role='dialog'][@aria-labelledby='add-students-to-group-title']//button[normalize-space()='Ləğv et']");
    private final By submitBtn = By.xpath("//div[@role='dialog'][@aria-labelledby='add-students-to-group-title']//button[normalize-space()='Əlavə et']");

    public AddStudentsPage(WebDriver driver) {
        super(driver);
    }

    public void clickOpen() {
        click(openBtn);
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

    public void selectFirstGroup() {
        new Select(visible(groupSelect)).selectByIndex(1);
    }

    public void typeEmails(String emails) {
        type(emailsInput, emails);
    }

    public void clickSubmit() {
        click(submitBtn);
    }

    public void clickCancel() {
        click(cancelBtn);
    }
}