Feature: Redis Integration Tests
  Test Redis cache integration for session and cart data

  @redis @integration
  Scenario: Save and retrieve session token from Redis
    Given I am logged in successfully
    When I save session to Redis
    Then I should retrieve session from Redis

  @redis @cart
  Scenario: Save cart data to Redis
    Given I am logged in successfully
    And I add product "Sauce Labs Backpack" to cart
    When I save cart ID "cart_12345" to Redis
    Then Redis should have cart data

  @redis @excel
  Scenario Outline: Data-driven Redis test with Excel
    Given I am logged in successfully
    When I save cart ID "<cart_id>" to Redis
    Then Redis should have cart data
    
    Examples:
      | cart_id     |
      | cart_1001   |
      | cart_1002   |
      | cart_1003   |