package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.JoinGroupPage;

public class JoinGroupSteps {

    private JoinGroupPage page() {
        return new JoinGroupPage(Hooks.driver);
    }

    @When("I open the Join Group section from the menu")
    public void openJoinGroup() {
        page().openFromMenu();
    }

    @Then("I should see the group code field and the send button")
    public void controlsVisible() {
        Assert.assertTrue(page().areControlsDisplayed(),
                "Kod sahəsi və ya 'Sorğu Göndər' düyməsi görünmür");
    }

    @Then("I should not see the Join Group menu item")
    public void menuHidden() {
        Assert.assertFalse(page().isMenuItemPresent(),
                "'Qrupa Üzv Ol' menyusu bu rolda görünməməli idi");
    }

    @When("I type {string} in the group code field")
    public void typeCode(String code) {
        page().typeCode(code);
    }

    @When("I click the send request button")
    public void clickSend() {
        page().clickSend();
    }

    @Then("the group code field should contain {string}")
    public void codeShouldContain(String expected) {
        Assert.assertEquals(page().getCodeValue(), expected,
                "Kod sahəsinin dəyəri gözlənilənlə uyğun deyil");
    }

    @Then("I should see the join group warning {string}")
    public void warningShown(String expected) {
        Assert.assertEquals(page().getPopupMessage(), expected,
                "Xəbərdarlıq mətni gözlənilənlə uyğun deyil");
    }

    @When("I close the join group warning")
    public void closeWarning() {
        page().closePopup();
    }
}