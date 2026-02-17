package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import utils.CommonMethods;
import utils.ConfigReader;

public class LoginValidationSteps extends CommonMethods {
    @Given("user is able to access HRMS application")
    public void user_is_able_to_access_hrms_application() {
        openBrowserAndLaunchApplication();

    }
    @When("user enters valid admin username and password")
    public void user_enters_valid_admin_username_and_password() {
        sendText(ConfigReader.read("userName"), loginPage.usernameField);
        sendText(ConfigReader.read("password"), loginPage.passwordField);

    }
    @When("user clicks on login button")
    public void user_clicks_on_login_button() {
        click(loginPage.loginButton);

    }
    @Then("user is able to login successfully")
    public void user_is_able_to_login_successfully() {
        Assert.assertTrue("Dashboard is not visible - login failed",
                dashboardPage.dashboardHeader.isDisplayed());

    }
    @When("user enters empty username and valid password")
    public void user_enters_empty_username_and_valid_password() {
        sendText("", loginPage.usernameField);
        sendText(ConfigReader.read("password"), loginPage.passwordField);

    }
    @Then("user should see required message for username")
    public void user_should_see_required_message_for_username() {
        Assert.assertTrue("Username 'Required' message not displayed",
                loginPage.usernameRequiredMessage.isDisplayed());

    }
    @Then("user should be able to correct inputs and try login again")
    public void user_should_be_able_to_correct_inputs_and_try_login_again() {
        sendText(ConfigReader.read("userName"), loginPage.usernameField);
        sendText(ConfigReader.read("password"), loginPage.passwordField);
        click(loginPage.loginButton);

    }
    @When("user enters valid admin username and empty password")
    public void user_enters_valid_admin_username_and_empty_password() {
        sendText(ConfigReader.read("userName"), loginPage.usernameField);
        sendText("", loginPage.passwordField);

    }
    @Then("user should see required message for password")
    public void user_should_see_required_message_for_password() {
        waitForVisibility(loginPage.passwordRequiredMessage);
        Assert.assertTrue(loginPage.passwordRequiredMessage.isDisplayed());
    }
    @When("user enters invalid username and password")
    public void user_enters_invalid_username_and_password() {
        sendText("invalid_user", loginPage.usernameField);
        sendText("invalid_pass", loginPage.passwordField);

    }
    @Then("user should see invalid credentials message")
    public void user_should_see_invalid_credentials_message() {
        Assert.assertEquals("Invalid credentials",
                loginPage.invalidCredentialsMessage.getText().trim());

    }



}

