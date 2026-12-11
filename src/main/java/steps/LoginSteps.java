package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.LoginPage;
import utils.Config;

public class LoginSteps {
    private LoginPage loginPage;

    @Given("I open the login page")
    public void openLoginPage() {
        loginPage = new LoginPage(Hooks.driver);
        loginPage.openPage();
    }

    @When("I login as {string}")
    public void loginAs(String user) {
        loginPage.login(Config.get(user + ".email"), Config.get(user + ".password"));
    }

    @When("I login as {string} with a wrong password")
    public void loginWithWrongPassword(String user) {
        loginPage.login(Config.get(user + ".email"), "wrong_password_123");
    }

    @When("I submit the empty login form")
    public void submitEmptyForm() {
        loginPage.login("", "");
    }

    @Then("I should be logged in")
    public void shouldBeLoggedIn() {
        Assert.assertTrue(loginPage.isLoggedIn(), "Login olmadı, hələ də /login səhifəsindədir");
    }

    @Then("I should stay on the login page")
    public void shouldStayOnLogin() {
        Assert.assertTrue(loginPage.isStillOnLogin(), "İstifadəçi login səhifəsindən çıxıb");
    }
}