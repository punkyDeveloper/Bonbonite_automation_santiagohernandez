Feature: Navigation to Shoes module on Bon-bonite website
  As a Bon-bonite website visitor
  I want to navigate to the Shoes module
  So that I can see the available products and their prices

  Scenario: Successful visualization of products in Shoes module
    Given the user is on the Bon-bonite home page
    When the user clicks on Zapatos in the navigation menu
    Then the system loads the Shoes module page
    And the user can see a list of products with images
    And each product shows its name and price clearly