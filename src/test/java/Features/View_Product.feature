@ViewProduct
Feature: View Product

  Scenario: View Men Jeans Product

    Given User signed in and open products page
    When  click on men products and select jeans then finally click on View product found below the product
    Then user should be navigated to a new webpage showing the details of the product