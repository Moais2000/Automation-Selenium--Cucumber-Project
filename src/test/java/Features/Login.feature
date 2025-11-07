@Login
Feature: Login

  Background:
    Given user open browser and navigate landing page

    @ValidLogin
    Scenario: Login successfully with valid data

      When user enter valid email and password and click on signin button
      Then user logged in successfully and navigated to home page


    @InvalidLogin
    Scenario: Invalid Login using invalid password and valid email

      When user enter valid email and invalid password by keeping it empty then click on signin button
      Then user cannot signin and error message should be appeared