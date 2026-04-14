Feature: PQRS form submission on Bon-bonite website
  As a Bon-bonite customer
  I want to send a petition, complaint, claim or suggestion
  So that the company can address my concerns

  Scenario: Successful submission of a PQRS form
    Given the user navigates to the PQRS section
    When the user selects the point of sale "24"
    And the user selects the document type "CC"
    And the user enters their document number "12345678"
    And the user enters their name in the form "Santiago Hernandez"
    And the user enters their address "Calle 33 42B-06 Medellin"
    And the user enters their phone "3001234567"
    And the user enters their email in the form "santiago.h@test.com"
    And the user selects the request type "Queja"
    And the user enters the message "Quisiera saber el estado de mi pedido 12345"
    And the user accepts the consent checkbox
    And the user clicks the send button
    Then the system confirms the PQRS form was sent successfully