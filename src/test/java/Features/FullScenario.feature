@FullScenario
Feature: Full Scenario Run

  Scenario: Complete run for a full scenario

    Given user has valid credentials and logged in
    When user finish all scenario run
    Then log out

