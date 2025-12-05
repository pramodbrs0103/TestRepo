Feature: Customer

#Scenario: Intialize browser,login to the application and close browser
#Given Login to the application using username and password
#When validate if the title is "ADCB"

Scenario Outline: Upload a customer list and send specific offer
Given User navigate to Customer page
When User click on the "Upload Customer List" button
And User choose a valid customer list file with CSV format
And User click Upload
Then User should see a confirmation message
Then User click on send offer to wallet
Then select the "<OfferName>", "<offerType>","<MerchantName>"
And select the trigger "<triggerOption>"
And send the offer

Examples:
| OfferName 							| offerType   	| triggerOption 					| MerchantName 	|
| Special Offer						| Fixed Value  	| None(send now)      		| Adidas				|
| BankAutomation 					|	Bank Offers  	| None(send now)      	  | Adidas				|
| FreeAutomation 					| Free-format   | A fixed date and time | Adidas				|
#| DiscountAutomation1			|	Discount			| A fixed date and time		| Adidas				| #discount offer is not working through automation
#| FreeAutomation 					| Free-format   | Each Customer's Birthday| Adidas				| 


Scenario Outline: Serach all offers and in Track job section with filters
Given User navigate to Customer page
Then verify offer in track job
Then I should see jobs filtered by "<fromDate>","<toDate>" "<Trigger_Type>", "<Offer>" and "<Status>"
Examples:
      | fromDate    | toDate     	| Trigger_Type | Offer       				| Status         |
    	| 2024-12-01  | 2024-12-31  |	Send Now      | Touchpoint Test       | Failed  			 |
      | 2024-12-01  | 2024-12-31  | Send Now     | OfferPublishCheck   | Completed  	   |
      | 2024-12-01  | 2024-12-31  | Send Now     | OfferPublishCheck   | Recalled       |
      | 2024-08-01  | 2024-09-30  | Send Now     | OfferPublishCheck   	  | Partially Completed  |
      | 2024-12-01  | 2024-12-31  | Fixed Date   | FreeFormat 	| Completed      |
      | 2024-12-01  | 2024-12-31  | Fixed Date   | test voucher1  | Cancelled      |
      | 2024-12-01  | 2024-12-31  | Birthday     | test voucher1  | Completed      |


Scenario Outline: View and Recall jobs
Given User navigate to Customer page
Then verify offer in track job
Then Select "<Offer>","<Status>" status from dropdown 
Given User navigate to Customer page
Then verify offer in track job
Then Verify "<Offer>" status is changed to Recalled

Examples:
|Offer|Status|
|FixedAutomationOffer|Completed|


Scenario: Search uploaded customer and export the report
Given User navigate to Customer page
When user enters Customer ID in serach box
And click on search button 
Then View Customer and offer name and status
Then Edit customer as "ADCB"
#Then Delete Customer
Then user click on export report
And clear the result by clicking on clear All button



 




