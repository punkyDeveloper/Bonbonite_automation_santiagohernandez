Feature: User account management on Bon-bonite website
  As an authenticated Bon-bonite user
  I want to update my personal information
  So that I can keep my data correct and up to date

  Scenario: Successful modification of user profile data
    Given the user is logged into Bon-bonite
    And the user navigates to My Account section
    When the user changes their first name to "Santiago"
    And the user changes their last name to "Hernandez"
    And the user clicks the save changes button
    Then the system confirms the changes were saved successfully