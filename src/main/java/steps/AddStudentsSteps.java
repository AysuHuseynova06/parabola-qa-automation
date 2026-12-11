package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.AddStudentsPage;

public class AddStudentsSteps {

    private AddStudentsPage page() {
        return new AddStudentsPage(Hooks.driver);
    }

    @When("I click the add students to group button")
    public void clickOpen() {
        page().clickOpen();
    }

    @Then("I should see the add students popup")
    public void popupOpen() {
        Assert.assertTrue(page().isModalOpen(), "'Qrupa tələbə əlavə et' pəncərəsi açılmadı");
    }

    @When("I select the first group in the add students popup")
    public void selectGroup() {
        page().selectFirstGroup();
    }

    @When("I type {string} in the students email field")
    public void typeEmails(String emails) {
        page().typeEmails(emails);
    }

    @When("I click the add students submit button")
    public void submit() {
        page().clickSubmit();
    }

    @When("I click the add students cancel button")
    public void cancel() {
        page().clickCancel();
    }

    @Then("the add students popup should stay open")
    public void popupStaysOpen() {
        Assert.assertTrue(page().isModalOpen(), "Pəncərə bağlandı, amma boş e-poçtla açıq qalmalı idi");
    }

    @Then("the add students popup should be closed")
    public void popupClosed() {
        Assert.assertTrue(page().isModalClosed(), "Pəncərə bağlanmadı");
    }
}