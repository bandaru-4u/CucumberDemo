Feature: Login & Place Order

Background: The common steps for each scenario.
   Given User launch Chrome Browser
    When User opens URL "https://rahulshettyacademy.com/client"
    

	
Scenario: Successful Login with Valid Credentials
	When User enters email as "pbandaru@clopay.com" and password as "Clopay1!"
    And click on Login
    Then Page Title should be "Let's Shop"
    And close browser
    
	 
Scenario Outline: Login Data Driven
  When User enters email as "<email>" and password as "<password>"
  And click on Login
  Then Page Title should be "Let's Shop"
  And close browser

Examples:
  | email                 | password  |
  | pbandaru@clopay.com   | Clopay1!  |
  | abc@clopay.com        | ClopayA1! |
	  
	  
Scenario: Place Order
  When User enters email as "pbandaru@clopay.com" and password as "Clopay1!"
  And click on Login
  When User adds "ZARA COAT 3" product to cart
  And CheckOut the Order
    Then " Thankyou for the order. " message should be displayed
    And close browser