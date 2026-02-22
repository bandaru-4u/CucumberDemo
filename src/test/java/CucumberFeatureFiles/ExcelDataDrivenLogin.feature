
Feature: Login Page Validation using Excel
  
  @sanity
    Scenario Outline: Login with multiple data sets using Excel
    Given User launch Chrome Browser
    When User opens URL "https://rahulshettyacademy.com/client"
    And log in with "<userkey>" from excel
    And click on Login
    Then Page Title should be "Let's Shop"
    And close browser 

Examples:
  | userkey |
  | valid   |
  | invalid |