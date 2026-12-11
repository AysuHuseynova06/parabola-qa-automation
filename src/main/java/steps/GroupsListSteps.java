package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.GroupsListPage;

public class GroupsListSteps {

    private GroupsListPage page() {
        return new GroupsListPage(Hooks.driver);
    }

    @When("I choose the search category {string}")
    public void chooseCategory(String name) {
        page().selectCategory(name);
    }

    @When("I search groups for {string}")
    public void searchGroups(String text) {
        page().search(text);
    }

    @Then("I should see the groups list text {string}")
    public void seeText(String text) {
        Assert.assertTrue(page().isTextOnPage(text),
                "Mətn görünmədi: " + text + " | Səhifədə: " + page().getResultsText());
    }

    @When("I go to page {int}")
    public void goToPage(int p) {
        page().goToPage(p);
    }

    @When("I go to the last page")
    public void goToLastPage() {
        page().goToPage(page().getTotalPages());
    }

    @When("I click the next page button")
    public void clickNext() {
        page().clickNext();
    }

    @When("I click the previous page button")
    public void clickPrev() {
        page().clickPrev();
    }

    @Then("the groups counter should show page {int}")
    public void counterShowsPage(int p) {
        page().waitForPage(p);
        Assert.assertEquals(page().getCurrentPage(), p, "Səhifə nömrəsi uyğun gəlmir");
    }

    @Then("the previous page button should be disabled")
    public void prevDisabled() {
        Assert.assertFalse(page().isPrevEnabled(), "Birinci səhifədə «Əvvəlki» aktiv olmamalı idi");
    }

    @Then("the next page button should be disabled")
    public void nextDisabled() {
        Assert.assertFalse(page().isNextEnabled(), "Son səhifədə «Növbəti» aktiv olmamalı idi");
    }

    @Then("the first page should contain 50 group rows")
    public void firstPage50() {
        int total = page().getTotal();
        Assert.assertTrue(total > 50, "Testin keçməsi üçün 50-dən çox qrup lazımdır, hazırda: " + total);
        Assert.assertEquals(page().visibleRowCount(), 50, "Birinci səhifədə 50 sətir olmalı idi");
    }

    @Then("the last page should contain the remaining group rows")
    public void lastPageRemainder() {
        int total = page().getTotal();
        int pages = page().getTotalPages();
        page().goToPage(pages);
        int expected = total - 50 * (pages - 1);
        Assert.assertEquals(page().visibleRowCount(), expected,
                "Son səhifədə qalan " + expected + " sətir olmalı idi");
    }
}