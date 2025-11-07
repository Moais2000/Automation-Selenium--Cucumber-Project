@AddToCart
Feature: Add to Cart

  Scenario: Adding a Product to Cart

    Given user in products page and click on view product to show details of product
    When User select a quantity and click on Add to Cart button
    Then Product should be added in the cart
