@RemoveFromCart
Feature: Remove From Cart

  Scenario: Remove a product from cart successfully

    Given user open cart to show his added products
    When user click on x button found in end of row of the product he want to remove
    Then product should be removed from cart
