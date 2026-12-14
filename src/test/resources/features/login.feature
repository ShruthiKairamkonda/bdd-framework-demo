Feature: Login
  Scenario: Successful login with valid credentials
    Given I am on the login page
    When I sign in with valid credentials
    Then I should see the dashboard
  Scenario: Invalid password is rejected
    Given I am on the login page
    When I sign in with an invalid password
    Then I should see an error message
