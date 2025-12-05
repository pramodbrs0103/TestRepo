Feature: Create Merchant
As a user, I want to fill out the Create Merchant form and submit it successfully.
  
#Scenario: Intialize browser,login to the application and close browser
#Given Login to the application using username and password
#When validate if the title is "ADCB"

  Scenario: Fill out and submit the Create Merchant form
    Given I am on the Create Merchant page
    When Enter Login Account field details
    And Upload a logo
    And Enter Company Legal Name 
    And Enter Arabic Company Legal Name 
    And Enter "TC" in the Company Short Name field
    And Enter "Test Company" in the Arabic Company Short Name field
    And Enter "This is a test merchant" in the Merchant Description field
    And Enter "Test Company" in the Arabic Merchant Description field
    And Enter "Test Group" in the Group Name field
    And Select "Air Ticket" from the Category dropdown
    And Select "United Arab Emirates" and "AED" from the Country & Currency dropdown
    And Enter "Test Address" in the Address field
    And Enter "Test Company4" in the Arabic Address field
    And Enter "John Doe" in the Contact field
    And Enter "971501234567" in the Phone field
    And Enter "contact@example.com" in the Email field
    And Enter "https://www.example.com" in the Website field
    And Upload a legal document
    And Set the valid date range to "2025/04/11" "2025/12/31"
    And Enter "Test" in Subvention
    And Enter "Test" in Handling Staff
	 	And Click the Save button
    
    
  Scenario: Search by Merchant Name
    Given I am on the Create Merchant page
    When enter company name in the Merchant Name field
    And click on the Search button
    And Click the edit button
    And Click the Save button
    Then View the Merchant
		
  	Scenario: Search by Merchant ID
    Given I am on the Create Merchant page
    When enter "20881752812695" in the Merchant ID field
    And click on the Search button
    Then search results should show Merchant ID "20881752812695"

  Scenario: Filter by Category
    Given I am on the Create Merchant page
    And Select "Air Ticket" from the Category dropdown1
    And click on the Search button
    Then search results should show Category "Air Ticket"

  Scenario: Filter by Status
    Given I am on the Create Merchant page
    When select "Active" from the Status dropdown
    And click on the Search button
    Then search results should show Status "Active"

  Scenario: Search with Expire Before Date
    Given I am on the Create Merchant page
    When enter "2025/07/18" in the Expire Before field
    And click on the Search button

  Scenario: Clear All Filters
    Given I am on the Create Merchant page
    When enter company name in the Merchant Name field
    When enter "20881752812695" in the Merchant ID field
    When click on the Clear All button