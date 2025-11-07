@LogOut
Feature: Logout

  Scenario: User Logout

    Given user already signed in by using valid data and navigated to home page
    When user click on Logout top of the home page
    Then user logged out and returned to login page