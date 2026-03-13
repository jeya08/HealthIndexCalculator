@HealthIndex
Feature: Health Index Calculation
 As a user
 I want to calculate my health index
 So that I can understand my health risk category
 Background:
   Given user opens the Health Index application
 # TC01, TC02 - Verify user can enter all personal and health parameters
 @Smoke @Calculation
 Scenario Outline: Calculate health index with valid health data
   When user enters name "<name>"
   And user enters age "<age>"
   And user enters weight "<weight>"
   And user enters height "<height>"
   And user enters systolic BP "<systolic>"
   And user enters diastolic BP "<diastolic>"
   And user selects pulse "<pulse>"
   And user clicks Calculate
   Then health score should be displayed
   And risk category should be displayed
 Examples:
   | name  | age | weight | height | systolic | diastolic | pulse  |
   | John  | 30  | 70     | 170    | 120      | 80        | 75 BPM |
   | Mary  | 25  | 60     | 165    | 110      | 70        | 72 BPM |
   | David | 40  | 85     | 175    | 130      | 85        | 80 BPM |
 # TC13 - Verify Health Index Score is generated
 @Smoke @Calculation
 Scenario: Health Index Score should be generated after calculation
   When user enters name "John"
   And user enters age "30"
   And user enters weight "70"
   And user enters height "170"
   And user enters systolic BP "120"
   And user enters diastolic BP "80"
   And user selects pulse "75 BPM"
   And user clicks Calculate
   Then health score should be displayed
 # TC15 - Verify risk category display
 # TC16 - Verify advisory message display
 # TC17 - Verify context-specific advisory
 @Smoke @Calculation
 Scenario Outline: Verify correct risk category and advisory are displayed
   When user enters name "<name>"
   And user enters age "<age>"
   And user enters weight "<weight>"
   And user enters height "<height>"
   And user enters systolic BP "<systolic>"
   And user enters diastolic BP "<diastolic>"
   And user selects pulse "<pulse>"
   And user clicks Calculate
   Then risk category should be "<expectedCategory>"
   And advisory message should be displayed
 Examples:
   | name  | age | weight | height | systolic | diastolic | pulse  | expectedCategory |
   | John  | 30  | 70     | 170    | 120      | 80        | 75 BPM | OPTIMAL          |
   | Alice | 45  | 110    | 160    | 160      | 100       | 60 BPM | STABLE           |
   | Bob   | 35  | 65     | 175    | 115      | 75        | 68 BPM | OPTIMAL          |
 # TC14 - Verify multiple calculations update score dynamically
 @Regression @Calculation
 Scenario: Multiple calculations should update score dynamically
   When user enters name "John"
   And user enters age "30"
   And user enters weight "70"
   And user enters height "170"
   And user enters systolic BP "120"
   And user enters diastolic BP "80"
   And user selects pulse "75 BPM"
   And user clicks Calculate
   Then health score should be displayed
   When user clicks Reset
   And user enters name "Mary"
   And user enters age "25"
   And user enters weight "60"
   And user enters height "165"
   And user enters systolic BP "110"
   And user enters diastolic BP "70"
   And user selects pulse "72 BPM"
   And user clicks Calculate
   Then health score should be displayed
 # TC06 - Validate valid boundary values are accepted
 @Regression @Calculation
 Scenario Outline: Valid boundary values should be accepted and score generated
   When user enters name "Test"
   And user enters age "<age>"
   And user enters weight "<weight>"
   And user enters height "<height>"
   And user enters systolic BP "<systolic>"
   And user enters diastolic BP "<diastolic>"
   And user selects pulse "<pulse>"
   And user clicks Calculate
   Then health score should be displayed
 Examples:
   | age | weight | height | systolic | diastolic | pulse   |
   | 1   | 20     | 120    | 61       | 40        | 40 BPM  |
   | 120 | 300    | 250    | 250      | 149       | 180 BPM |
 # FRD score range check: min=5, max=100
 @Regression @Calculation
 Scenario Outline: Health score should always be within valid FRD range
   When user enters name "<name>"
   And user enters age "<age>"
   And user enters weight "<weight>"
   And user enters height "<height>"
   And user enters systolic BP "<systolic>"
   And user enters diastolic BP "<diastolic>"
   And user selects pulse "<pulse>"
   And user clicks Calculate
   Then health score should be between 5 and 100
 Examples:
   | name | age | weight | height | systolic | diastolic | pulse  |
   | Sam  | 32  | 75     | 170    | 120      | 80        | 75 BPM |
   | Tina | 28  | 62     | 160    | 115      | 72        | 70 BPM |
 # TC32 - Verify reset button clears all fields
 @Regression
 Scenario: Reset button should clear all input fields
   When user enters name "John"
   And user enters age "30"
   And user enters weight "70"
   And user enters height "170"
   And user enters systolic BP "120"
   And user enters diastolic BP "80"
   And user clicks Reset
   Then all fields should be cleared