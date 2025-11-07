@SearchProducts
Feature: Search on Products

  Background:
    Given user already signed in and navigated to products page


  @SearchByFullName
  Scenario: Search about specific product by name

    When user write specific product name in the search field and click on search button
    Then Products should be filtered and products with name have the same name entered by user in search field should only appeared


  @SearchByIncompleteName
  Scenario: Search Using incomplete product name

    When user write incomplete product name like one character for an example in the search field and click on search button
    Then Products should be filtered and display products that have this character in their name
