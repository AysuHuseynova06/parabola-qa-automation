package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.text.Normalizer;
import java.time.Duration;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class GroupsListPage extends BasePage {
    private final By categoryCombo = By.cssSelector("button[aria-labelledby='groups-search-type-label']");
    private final By searchInput = By.cssSelector("label[class*='_searchField_'] input[type='search']");
    private final By counter = By.xpath("//p[contains(@class,'_count_') and contains(.,'Cəmi')]");
    private final By groupRows = By.xpath("//table//tbody/tr[.//button[@title='Üzvlərə bax']]");
    private final By prevBtn = By.xpath("//div[contains(@class,'results-pagination')]//button[contains(normalize-space(),'Əvvəlki')]");
    private final By nextBtn = By.xpath("//div[contains(@class,'results-pagination')]//button[contains(normalize-space(),'Növbəti')]");

    public GroupsListPage(WebDriver driver) {
        super(driver);
    }

    public void selectCategory(String name) {
        click(categoryCombo);
        click(By.xpath("//button[@role='option'][normalize-space()='" + name + "']"));
    }

    public void search(String text) {
        WebElement input = visible(searchInput);
        input.click();
        input.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        input.sendKeys(text);
        if (!waitFilterApplied()) {
            setValueWithEvents(input, text);
            waitFilterApplied();
        }
    }

    private boolean waitFilterApplied() {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(4)).until(d -> {
                List<WebElement> c = d.findElements(counter);
                return !c.isEmpty() && fold(c.get(0).getText()).contains("netice");
            });
        } catch (TimeoutException e) {
            return false;
        }
    }

    private void setValueWithEvents(WebElement input, String text) {
        ((JavascriptExecutor) driver).executeScript(
                "const el = arguments[0]; const v = arguments[1];" +
                        "const setter = Object.getOwnPropertyDescriptor(window.HTMLInputElement.prototype, 'value').set;" +
                        "setter.call(el, '');" +
                        "el.dispatchEvent(new Event('input', {bubbles: true}));" +
                        "setter.call(el, v);" +
                        "el.dispatchEvent(new Event('input', {bubbles: true}));" +
                        "el.dispatchEvent(new Event('change', {bubbles: true}));",
                input, text);
    }

    private String fold(String s) {
        if (s == null) return "";
        String n = Normalizer.normalize(s.replace('\u00A0', ' '), Normalizer.Form.NFD).replaceAll("\\p{M}+", "");
        n = n.replace('ı', 'i').replace('İ', 'i').replace('ə', 'e').replace('Ə', 'e');
        return n.replaceAll("\\s+", " ").trim().toLowerCase(Locale.ROOT);
    }

    private String bodyText(WebDriver d) {
        Object body = ((JavascriptExecutor) d).executeScript("return document.body.innerText;");
        return String.valueOf(body);
    }

    public boolean isTextOnPage(String text) {
        final String expected = fold(text);
        ExpectedCondition<Boolean> condition = d -> fold(bodyText(d)).contains(expected);
        try {
            return wait.until(condition);
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String getResultsText() {
        List<WebElement> c = driver.findElements(counter);
        String counterText = c.isEmpty() ? "?" : c.get(0).getText();
        List<WebElement> bodies = driver.findElements(By.cssSelector("table tbody"));
        String tableText = bodies.isEmpty() ? "?" : bodies.get(bodies.size() - 1).getText();
        String t = ("Sayğac: " + counterText + " | Cədvəl: " + tableText).replaceAll("\\s+", " ").trim();
        return t.length() > 400 ? t.substring(0, 400) : t;
    }

    public String getCounterText() {
        return visible(counter).getText();
    }

    public int getTotal() {
        Matcher m = Pattern.compile("Cəmi\\s+(\\d+)\\s+qrup").matcher(getCounterText());
        if (!m.find()) throw new IllegalStateException("Sayğac formatı tanınmadı: " + getCounterText());
        return Integer.parseInt(m.group(1));
    }

    public int getCurrentPage() {
        return pageInfo(1);
    }

    public int getTotalPages() {
        return pageInfo(2);
    }

    private int pageInfo(int group) {
        Matcher m = Pattern.compile("Səhifə\\s+(\\d+)\\s*/\\s*(\\d+)").matcher(getCounterText());
        if (!m.find()) throw new IllegalStateException("Səhifə sayğacı tapılmadı: " + getCounterText());
        return Integer.parseInt(m.group(group));
    }

    public int visibleRowCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(groupRows));
        return (int) driver.findElements(groupRows).stream().filter(WebElement::isDisplayed).count();
    }

    public void goToPage(int page) {
        click(By.xpath("//div[contains(@class,'results-pagination-pages')]//button[normalize-space()='" + page + "']"));
        waitForPage(page);
    }

    public void clickNext() {
        click(nextBtn);
    }

    public void clickPrev() {
        click(prevBtn);
    }

    public void waitForPage(int page) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(counter, "Səhifə " + page + " /"));
    }

    public boolean isPrevEnabled() {
        return visible(prevBtn).isEnabled();
    }

    public boolean isNextEnabled() {
        return visible(nextBtn).isEnabled();
    }
}