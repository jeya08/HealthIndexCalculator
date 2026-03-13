@HealthIndex
Feature: Input Field Validation
 To ensure correct data entry
 The system should validate all health inputs before calculation
 Background:
   Given user opens the Health Index application
 # TC03 - Validate numeric-only fields reject letters
 @Validation
 Scenario Outline: Numeric fields should reject alphabetic input
   When user enters age "<invalidAge>"
   And user clicks Calculate
   Then validation message should be displayed
 Examples:
   | invalidAge |
   | abc        |
   | twelve     |
 # TC04 - Validate symbol rejection in numeric fields
 @Validation
 Scenario Outline: Numeric fields should reject symbols
   When user enters age "<invalidAge>"
   And user clicks Calculate
   Then validation message should be displayed
 Examples:
   | invalidAge |
   | @#$        |
   | !30        |
 # TC05 - Validate negative boundary values are rejected
 @Validation
 Scenario Outline: System should reject negative and zero values
   When user enters age "<age>"
   And user clicks Calculate
   Then validation message should be displayed
 Examples:
   | age |
   | -1  |
   | 0   |
 # TC - Validate empty form submission
 @Validation
 Scenario: Empty form submission should show validation message
   When user clicks Calculate
   Then validation message should be displayed
 # TC - Validate mandatory name field
 @Validation
 Scenario Outline: Mandatory name field validation
   When user enters name "<name>"
   And user clicks Calculate
   Then validation message should be displayed
 Examples:
   | name |
   |      |
 # TC - Validate systolic must be greater than diastolic
 @Validation
 Scenario Outline: Systolic BP must be greater than diastolic BP
   When user enters systolic BP "<systolic>"
   And user enters diastolic BP "<diastolic>"
   And user clicks Calculate
   Then validation error should be displayed
 Examples:
   | systolic | diastolic |
   | 80       | 100       |
   | 90       | 110       |
   | 70       | 85        |
 # TC10 - Validate PP boundary: systolic equal to diastolic
 @Validation
 Scenario: Systolic equal to diastolic should show validation error
   When user enters systolic BP "100"
   And user enters diastolic BP "100"
   And user clicks Calculate
   Then validation error should be displayed
 # TC05 - Validate age boundary conditions from FRD
 @Validation
 Scenario Outline: Validate age boundary conditions
   When user enters age "<age>"
   Then age should be accepted
 Examples:
   | age |
   | 1   |
   | 18  |
   | 65  |
   | 120 |
 # TC05 - Validate weight boundary conditions from FRD
 @Validation
 Scenario Outline: Validate weight boundary conditions
   When user enters weight "<weight>"
   Then weight should be accepted
 Examples:
   | weight |
   | 20     |
   | 50     |
   | 75     |
   | 120    |
 # TC05 - Validate height boundary conditions from FRD
 @Validation
 Scenario Outline: Validate height boundary conditions
   When user enters height "<height>"
   Then height should be accepted
 Examples:
   | height |
   | 120    |
   | 160    |
   | 180    |
   | 200    |
 # FRD hard limits - values outside allowed range
 @Validation
 Scenario Outline: Values outside FRD hard limits should be rejected
   When user enters systolic BP "<systolic>"
   And user enters diastolic BP "<diastolic>"
   And user clicks Calculate
   Then validation error should be displayed
 Examples:
   | systolic | diastolic |
   | 59       | 40        |
   | 251      | 150       |