@AddFeedback
Feature: Adding a Review On Product

  Scenario: Adding a valid Review using name , email , and feedback message

    Given user now viewing a specific product details after signing in and click on view product in products page
    When User enter his name,email, and a feedback message then click on submit button
    Then His feedback should submitted successfully with a message should be appeared to inform him with that