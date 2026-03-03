Feature: Create a new person
  As an admin, I want to add a new person to the system.

  Scenario: Successfully create a person
    Given the "create Person" API is available
    When I send a POST request with name "John Doe2" and address "123 Java Lane"
    Then the response status code should be 201
    And the response should contain the name "John Doe2"
    And the response should have an id
    And the person "John Doe2" should exist in the database with address "123 Java Lane"

  Scenario Outline: Successfully create multiple persons
    Given the "create Person" API is available
    When I send a POST request with name "<name>" and address "<address>"
    Then the response status code should be 201
    And the response should contain the name "<name>"
    And the person "<name>" should exist in the database with address "<address>"

    Examples:
      | name | address        |
      | Tom  | 12 Bank        |
      | John | 12 Ontario ave |
      | Jack | 2 naperville   |