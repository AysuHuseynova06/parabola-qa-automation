package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.GroupsPage;

public class GroupsUiSteps {
    private static int countBefore;

    @When("I remember the total group count")
    public void rememberCount() {
        countBefore = groups().getTotalGroupCount();
    }

    @Then("the total group count should be unchanged")
    public void countUnchanged() {
        groups().isModalClosed();
        Assert.assertEquals(groups().getTotalGroupCount(), countBefore,
                "Boş adla qrup yaradıldı, sayğac dəyişdi");
    }
    private GroupsPage groups() {
        return new GroupsPage(Hooks.driver);
    }

    private static String uniqueName;

    @When("I open the Student Groups page from the menu")
    public void openFromMenu() {
        groups().openFromMenu();
    }

    @Then("I should see the Student Groups page")
    public void seeGroupsPage() {
        Assert.assertTrue(groups().isHeadingDisplayed(), "Tələbə Qrupları səhifəsi açılmadı");
    }

    @Then("I should see the create button and the category selector")
    public void seeMainControls() {
        Assert.assertTrue(groups().areMainControlsDisplayed(), "Əsas elementlər görünmür");
    }

    @When("I click the create group button")
    public void clickCreate() {
        groups().clickCreate();
    }

    @Then("I should see the new group popup")
    public void seePopup() {
        Assert.assertTrue(groups().isModalOpen(), "Yeni qrup pəncərəsi açılmadı");
    }

    @When("I enter a unique group name")
    public void enterUniqueName() {
        uniqueName = "UI-auto-" + System.currentTimeMillis();
        groups().enterName(uniqueName);
    }

    @When("I enter group name {string}")
    public void enterName(String name) {
        groups().enterName(name);
    }

    @When("I confirm the popup")
    public void confirmPopup() {
        groups().clickOk();
    }

    @When("I cancel the popup")
    public void cancelPopup() {
        groups().clickCancel();
    }

    @Then("the popup should be closed")
    public void popupClosed() {
        Assert.assertTrue(groups().isModalClosed(), "Pəncərə bağlanmadı");
    }

    @Then("the popup should stay open")
    public void popupStaysOpen() {
        Assert.assertTrue(groups().isModalOpen(), "Pəncərə bağlandı, amma qalmalı idi");
    }

    @Then("I should see the group created success message")
    public void seeSuccessMessage() {
        Assert.assertTrue(groups().isSuccessPopupShown(), "Uğur mesajı görünmədi");
    }

    @When("I close the success popup")
    public void closeSuccessPopup() {
        groups().closeSuccessPopup();
    }

    @When("I open the category selector")
    public void openCategory() {
        groups().openCategoryCombo();
    }

    @Then("I should see category options")
    public void seeCategoryOptions() {
        Assert.assertTrue(groups().categoryOptionsCount() > 0, "Kateqoriya seçimləri görünmür");
    }

    @Then("I should not see the Student Groups menu item")
    public void noGroupsMenu() {
        Assert.assertFalse(groups().isMenuItemPresent(), "Şagirdin menyusunda Tələbə Qrupları görünür");
    }
}