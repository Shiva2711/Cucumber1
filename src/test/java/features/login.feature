Feature: Application login

#Scenario: Home Page default login
#Given User is on landing page
#When user login to aplication with "rbtest51" & "Test@123"
#Then Homepage is populated
#And Cards displayed is "True"
#And User quit the browser

Scenario Outline: Home Page default login
Given User is on landing page
When user login to aplication with "<username>" & "<password>"
Then Homepage is populated
#And Cards displayed is "False"
And User quit the browser

Examples:
	|username|password|
	|rbtest91|Test@123|
	|rbtest89|Test@123|
	|rbtest51|Test@123|
