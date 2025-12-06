Feature: UI Validation

  @ui @smoke
  Scenario: Verify page title
    Given I am on the homepage
    Then verify page title contains "Swag Labs"