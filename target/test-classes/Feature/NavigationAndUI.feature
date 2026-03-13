@HealthIndex

Feature: Navigation and UI

  As a user

  I want to navigate between pages

  So that I can access all features of the application

  Background:

    Given user opens the Health Index application

  # TC30 - Verify navigation to About page

  @Navigation

  Scenario: User should navigate to About page

    When user clicks About link

    Then About page should be displayed

  # TC31 - Verify return navigation back to calculator

  @Navigation

  Scenario: User should return to calculator from About page

    When user clicks About link

    And user clicks Home link

    Then Health Index calculator should be displayed

  # TC33 - Verify instructions/ranges are displayed on page

  @Navigation

  Scenario: Health ranges and instructions should be displayed on calculator page

    Then health ranges section should be displayed

  # TC34 - Verify page title and basic UI elements load correctly

  @Navigation

  Scenario: Calculator page should load with correct title

    Then page title should be "Health Index Evaluator"
 