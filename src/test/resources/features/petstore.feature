Feature: Pet Store API - Pet Management

  Background:
    Given the Pet Store API is available

  Scenario: Add a new pet
    When I add a new pet with name "Rex" and status "available"
    Then the response status should be 200
    And the pet name should be "Rex"

  Scenario: Get pets by status available
    When I request all pets with status "available"
    Then the response status should be 200
    And the response should contain at least 1 pet

  Scenario: Get pets by status sold
    When I request all pets with status "sold"
    Then the response status should be 200

  Scenario: Update pet status
    When I update pet with id 1 to status "sold"
    Then the response status should be 200

  Scenario: Delete non-existent pet returns 404
    When I delete pet with id 999
    Then the response status should be 404

