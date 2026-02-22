
Feature: Jenkins Integration Feature
  
  Background: The common steps for each scenario.
   Given User launch Chrome Browser
    When User opens URL "https://rahulshettyacademy.com/client"
    

	
Scenario: Jenkins Integration Scenario
	When User enters email as "pbandaru@clopay.com" and password as "Clopay1!"
    And click on Login
    Then Page Title should be "Let's Shop"
    And close browser