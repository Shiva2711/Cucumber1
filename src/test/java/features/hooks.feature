Feature: Hooks Concept

@First
Scenario: Open My Account
Given User is in the home page
When User click on My Account
Then User move to home page

@Second
Scenario: Complete KYC
Given User is on the Myaccount Page
When User Click on KYC Page
Then User move to KYC Page
And User Enter PAN and Aadhar Details
Then User sumbit the PAN and Aadhar Details

@Third
Scenario: Change Password
Given User is on the profile page
When user click in the Change Password page
Then User move to Change Password Page
And User Enter New Password
Then User Submit the New Passord