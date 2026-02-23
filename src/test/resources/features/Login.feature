Feature: Login Test

  Scenario Outline: To verify that user is able to login and redirected to Dashboard
    Given User navigates to the OrangeHRM login page
    Then Login page should be displayed with required elements
    When User enters username "<Username>"
    And User enters password "<Password>"
    And User clicks on the login button
    Then User should be redirected to the dashboard page
    And Dashboard page title should be displayed

    Examples:
      | Username | Password |
      | Admin    | admin123 |