package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import utils.CommonMethods;
import utils.ConfigReader;

import java.util.List;
import java.util.Map;

public class AddEmployeeSteps extends CommonMethods {
    private String createdEmpId;

    @Given("admin user is logged into HRMS application")
    public void admin_user_is_logged_into_hrms_application() {
        sendText(ConfigReader.read("userName"), loginPage.usernameField);
        sendText(ConfigReader.read("password"), loginPage.passwordField);
        click(loginPage.loginButton);

        Assert.assertTrue("Login failed - Dashboard not visible",
                dashboardPage.dashboardHeader.isDisplayed());

    }

    @Given("admin navigates to Add Employee page")
    public void admin_navigates_to_add_employee_page() {
        dashboardPage.navigateToAddEmployee();
        Assert.assertTrue("Add Employee page not opened",
                addEmployeePage.addEmployeeHeader.isDisplayed());

    }

    @When("admin adds employee using details")
    public void admin_adds_employee_using_details(DataTable dataTable) {

        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        Map<String, String> data = rows.get(0);

        String firstName = data.get("firstName") ;
        String middleName = data.get("middleName") ;
        String lastName = data.get("lastName");

        sendText(firstName, addEmployeePage.firstNameField);
        sendText(middleName, addEmployeePage.middleNameField); // optional
        sendText(lastName, addEmployeePage.lastNameField);

        // Employee ID is auto-generated: capture BEFORE Save
        createdEmpId = addEmployeePage.employeeIdField.getAttribute("value");
    }


    @When("admin clicks on save button")
    public void admin_clicks_on_save_button() {
        click(addEmployeePage.saveButton);

    }

    @Then("system should generate a unique employee id")
    public void system_should_generate_a_unique_employee_id() {

        Assert.assertNotNull("Employee id was null", createdEmpId);
        Assert.assertFalse("Employee id was empty", createdEmpId.trim().isEmpty());

        Assert.assertTrue("Personal Details page not displayed after save",
                addEmployeePage.personalDetailsHeader.isDisplayed());
    }

    @Then("employee record should be visible in employee list")
    public void employee_record_should_be_visible_in_employee_list() {

        dashboardPage.navigateToEmployeeList();

        Assert.assertTrue("Employee List page not opened",
                employeeListPage.employeeInformationHeader.isDisplayed());

        employeeListPage.searchByEmployeeId(createdEmpId);

        // safer check: element might not exist unless no results
        Assert.assertTrue("Employee not found in Employee List",
                employeeListPage.isEmployeePresent());

        String actualId = employeeListPage.getFirstEmployeeId();
        Assert.assertEquals("Employee ID mismatch in Employee List",
                createdEmpId, actualId);
    }

    @Then("required message should be displayed for first name")
    public void required_message_should_be_displayed_for_first_name() {
        Assert.assertTrue("Required message not displayed for first name",
                addEmployeePage.firstNameRequiredMessage.isDisplayed());
    }

    @Then("required message should be displayed for last name")
    public void required_message_should_be_displayed_for_last_name() {
        Assert.assertTrue("Required message not displayed for last name",
                addEmployeePage.lastNameRequiredMessage.isDisplayed());
    }
}