@registerTest @regression
Feature: To validate user can able to do register successfully

@validRegister
Scenario: To validate success message after register
	Given To click on register new membership link
	And To locate name textbox & enter name "Queue"
	And To locate mobile textbox & enter mobile "9145425444"
	And To locate email textbox & enter email "queue@gmail.com"
	And To locate password textbox & enter password "123123"
	When To locate submit button & click on it
	Then To verify success message "User registered successfully." 
	
@invalidRegister
Scenario Outline: To validate invalid test for register form
	Given To click on register new membership link
	And To locate name textbox & enter name "<userName>"
	And To locate mobile textbox & enter mobile "<userMobile>"
	And To locate email textbox & enter email "<userEmail>"
	And To locate password textbox & enter password "<userPassword>"
	When To locate submit button & click on it
	Then To verify register page title "Queue Codes | Registration Page"
	Examples:
	|testName							|userName|userMobile|		userEmail   |userPassword|
	|All are empty				|				 |					|								|			 			 |
	|userName is empty		|			   |9145425551|queue@gmail.com|   123123	 |
	|userMobile is empty	|queue   |					|queue@gmail.com|   123456	 |
	|userEmail is empty   |queue   |9145425444|								|		123123	 |
	|userPassword is empty|queue   |9145425442|queue@gmail.com|			 			 |
	
	
