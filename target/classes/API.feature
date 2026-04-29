@Smoke @Regression @Functional
Feature: Create new data with Post Function 
Background: 
Given Create a new request and add data test data (JSON)

	@Positive @TC_PBAPI1
	Scenario: As a Post Function user, I can create new data
	
		When data is sent with Post method and URL
		Then check status code to be 200
		And check response time to be below 2000
		And check response header Contain-Type == application/json 
		And check for response body to contain key = Name
		And check for response body to contain key = Salary
		And check for response body to contain value = Moeze
		And check for response body to contain value = 5000
		
	@Negative @TC_PBAPI1
	Scenario: As a Post Function user, I can create new data

		When data is sent with Post method and URL
		Then check status code to not be 400
		And check status code to not be 500
		And check response time to not be above 2000
		And check response header Contain-Type to not equal text
		And check for response body to not be null
		And check for response body to not contain key = Address
		And check for response body to not contain key = DOB
		And check for response body to not contain value = Adam
		And check for response body to not contain value = 15000