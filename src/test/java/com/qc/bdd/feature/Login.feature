@loginTest @regression
Feature: To validate login page scenarios from queue codes application

@validLogin @sanity
Scenario: To validate user should be login successfully with valid creadentials
		Given To locate on email text-box & enter email "queuecodes@gmail.com"
		And To locate on password text-box & enter password "123456"
		When To locate on submit button & click on it
		Then To verify user should be on "Queue Codes | Dashboard"
		And To locate on logout button & click on it
		
@invalidLogin		
Scenario Outline: To validate login feature with invalid testdata
		Given To locate on email text-box & enter email "<userName>"
		And To locate on password text-box & enter password "<userPassword>"
		When To locate on submit button & click on it
		Then To verify user should be on "Queue Codes | Log in"
		Examples:
		|			testName			|			userName			 |userPassword|
		|Both are empty			|										 |						|
		|Email is empty			|										 |123456			|
		|Password is empty  |queuecodes@gmail.com|						|
		|Both are invalid   |quwuw@gmail.com     |123123			|
		|Email is invalid   |ququq@gmail.com     |123456			|
		|Password is invalid|queuecodes@gmail.com|123123			|
