Feature: Navigation to Outlet module on Bon-bonite website
  As a Bon-bonite website visitor
  I want to access the Outlet module
  So that I can see products with special discounts

  Scenario: Successful visualization of discounted products in Outlet module
    Given the user is on the Bon-bonite main page
    When the user clicks on Outlet in the navigation menu
    Then the system loads the Outlet module page
    And the user can see products with discounted prices