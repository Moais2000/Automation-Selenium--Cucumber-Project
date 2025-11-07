@Registration
Feature: SignUp

  Background:
     Given user open browser and navigate landing page

  @Valid_SignUp
  Scenario: SignUp Successfully with valid data

     When user enter valid name and email then click on signup button
     And entering valid data for all mandatory fields plus title and date of birth in the creating account page

     Then user should be registered successfully and navigated to confirmation page with a button used to complete the process

  @Invalid_SignUp
  Scenario: Invalid SignUp using duplicated email and using valid name

    When user enter invalid email that has already resgistered before then click on signup button while using a valid name
    Then user shouldn't be registered with an error message appeared
