Feature: ADCB Web Portal Page Automation

#Scenario: Intialize browser,login to the application and close browser
#Given Login to the application using username and password
#When validate if the title is "ADCB"

Scenario: User views all available web portals
    When user navigates to the ADCB web portal page

Scenario: User adds offers on Conventional Website
    Given user is on the Conventional Website portal
    When user selects category
    And Click on Add-Offers
    And enters "Special Offer" in Offer Name
    And clicks Search
    And Select the offer
    Then Click on confirm-adding
    Then the matching offers should be displayed
    
Scenario: User searches for offers on Conventional Website
		When enter  "Special Offer" in Offer Name on Search Status page
    And clicks Search on Search Status page
    
  
