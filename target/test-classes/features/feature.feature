@login
Feature: Login functionality

  Scenario Outline: Successful login with valid credentials
    Given User is on login page
    When User enters valid username "<username>"
    And User enters valid password "<password>"
    And User clicks on the login button
    Then User should be redirected to the homepage
    And User should see their profile name displayed

    Examples: 
      | username  | password |
      | Jeeva1998 | Jeeva123 |