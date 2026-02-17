Feature: Login validation for HRMS portal

  Background:
    #Given user is able to access HRMS application

  @sprint1
  Scenario: Valid admin login
    When user enters valid admin username and password
    And user clicks on login button
    Then user is able to login successfully

  @sprint1
  Scenario: Empty username should show Required message
    When user enters empty username and valid password
    And user clicks on login button
    Then user should see required message for username
    And user should be able to correct inputs and try login again

  @sprint1
  Scenario: Empty password should show Required message
    When user enters valid admin username and empty password
    And user clicks on login button
    Then user should see required message for password
    And user should be able to correct inputs and try login again

  @sprint1
  Scenario: Invalid credentials should show Invalid credentials message
    When user enters invalid username and password
    And user clicks on login button
    Then user should see invalid credentials message
    And user should be able to correct inputs and try login again

