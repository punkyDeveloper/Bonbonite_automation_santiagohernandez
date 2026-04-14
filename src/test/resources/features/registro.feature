Feature: User registration on Bon-bonite website
  As a potential Bon-bonite customer
  I want to register on the website
  So that I can make purchases online

  Scenario: Successful registration of a new user
    Given the user is on the Bon-bonite registration page
    When the user clicks the show register button
    And the user enters a unique cedula number
    And the user enters their first name "Santiago"
    And the user enters their last name "Hernandez"
    And the user enters a valid unique email
    And the user enters the registration password "Prueba1234!"
    And the user accepts the data policy
    And the user submits the registration form
    Then the system shows a successful registration message