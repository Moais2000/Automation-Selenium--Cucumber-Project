@MakeOrderWithPayment
Feature: Make an Order with payment

  Scenario: Make an order with payment

    Given user already select specific products and them to his cart and open cart page
    When user click on proceed to checkout button in cart page then navigated to checkout page and click on place an order button
    And enter payment info like name on card , card number,expiry month and year then click on confirm button in the payment page
    Then payment process should be completed and the order is placed successfully and cart is returned empty

