Feature: Add Employee to HRMS

  Background:
    Given admin user is logged into HRMS application
    And admin navigates to Add Employee page

    @sprint1
    Scenario: Add employee without providing employee ID
      When admin adds employee using details
        | firstName | middleName | lastName |
        | James  | MS          | Potter   |
      And admin clicks on save button
      Then system should generate a unique employee id
      And employee record should be visible in employee list

  @sprint1
  Scenario: First name is required
    When admin adds employee using details
      | firstName | middleName | lastName |
      |           | MS         | Potter  |
    And admin clicks on save button
    Then required message should be displayed for first name

  @sprint1
  Scenario: Last name is required
    When admin adds employee using details
      | firstName | middleName | lastName |
      | James    | MS          |          |
    And admin clicks on save button
    Then required message should be displayed for last name

  @sprint1
  Scenario: Middle name is optional
    When admin adds employee using details
      | firstName | middleName | lastName |
      | James    |            | Potter   |
    And admin clicks on save button
    Then system should generate a unique employee id
    And employee record should be visible in employee list
