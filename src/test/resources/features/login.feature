@login
Feature: Login functionality
  As a registered user
  I want to log in to the application
  So that I can access the products page

  Background:
    Given I am on the login page

  @smoke
  Scenario: Successful login with valid credentials
    When I log in with username "standard_user" and password "secret_sauce"
    Then I should see the products page

  Scenario: Login is rejected with an invalid password
    When I log in with username "standard_user" and password "wrong_password"
    Then I should see an error message containing "Username and password do not match"

  Scenario: Login is rejected for a locked out user
    When I log in with username "locked_out_user" and password "secret_sauce"
    Then I should see an error message containing "Sorry, this user has been locked out"
