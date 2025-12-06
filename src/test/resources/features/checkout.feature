Feature: Checkout Process

  @checkout @smoke
  Scenario: Complete checkout
    Given I am logged in successfully
    And I add product "Sauce Labs Backpack" to cart
    When I proceed to checkout with "John" "Doe" "12345"
    Then order should be confirmed

  @checkout @excel
  Scenario: Checkout with Excel data
    Given I am logged in successfully
    And I add product "Sauce Labs Backpack" to cart
    When I checkout with data from Excel
    Then order should be confirmed