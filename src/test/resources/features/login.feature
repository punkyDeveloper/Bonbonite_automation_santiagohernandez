Feature: User authentication on Bon-bonite website
  As a registered Bon-bonite user
  I want to log in with my credentials
  So that I can access my account and make purchases

  Scenario: Successful login with valid credentials
    Given the user is on the login page
    When the user enters the email "38791449"
    And the user enters the login password "Prueba1234!"
    And the user clicks the login button
    Then the system authenticates the user successfully
    And the user can see their active session

  Scenario: Failed login with wrong password
    Given the user is on the login page
    When the user enters the email "38791449"
    And the user enters the login password "ClaveMAL999"
    And the user clicks the login button
    Then the system shows an invalid credentials error message
    And the user remains on the login page