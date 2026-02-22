Feature: Login Page Validation using Json
  
  @sanity
    Scenario Outline: Login with multiple data sets using Json
    Given User launch Chrome Browser
    When User opens URL "https://rahulshettyacademy.com/client"
    And log in with "<userkey>" from json
    And click on Login
    Then Page Title should be "Let's Shop"
    And close browser 

Examples:
  | userkey |
  | valid   |
  | invalid |