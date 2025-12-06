Feature: Products on SauceDemo

  @product @smoke
  Scenario: Add product to cart
    Given I am logged in successfully
    When I add product "Sauce Labs Backpack" to cart
    Then cart should have 1 items

  @product
  Scenario: Add multiple products
    Given I am logged in successfully
    When I add product "Sauce Labs Backpack" to cart
    And I add product "Sauce Labs Bike Light" to cart
    Then cart should have 2 items