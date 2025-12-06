Feature: Login to SauceDemo

  @smoke @login
  Scenario: Successful login with valid credentials
    Given I am on the homepage
    When I login with username "standard_user" and password "secret_sauce"
    Then I should be on products page

  @login
  Scenario: Login with invalid credentials
    Given I am on the homepage
    When I login with username "invalid" and password "invalid"
    Then I should see login error

  @login
  Scenario: Login with locked out user
    Given I am on the homepage
    When I login with username "locked_out_user" and password "secret_sauce"
    Then I should see login error

  @login
  Scenario: Login with empty fields
    Given I am on the homepage
    When I login with username "" and password ""
    Then I should see login error