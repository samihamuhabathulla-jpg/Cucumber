@LoginFeature
Feature: Login functionality of DemoBlaze

  @ValidLogin
  Scenario: Login with valid credentials
    Given user is on DemoBlaze homepage
    And user clicks on Login button
    When user enters valid username "samihaM"
    And user enters valid password "2005"
    And user clicks on Login submit button
    Then user should be logged in successfully 

  @InvalidLogin
  Scenario: Login with invalid credentials
    Given user is on DemoBlaze homepage
    And user clicks on Login button
    When user enters invalid username "samiha"
    And user enters invalid password "5002"
    And user clicks on Login submit button
    Then user should see login error message

  @EmptyLogin
  Scenario: Login with empty fields
    Given user is on DemoBlaze homepage
    And user clicks on Login button
    When user leaves username empty
    And user leaves password empty
    And user clicks on Login submit button
    Then user should see validation alert