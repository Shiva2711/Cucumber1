Feature: Tags Concept

@Smoke @Regression @EndtoEnd
Scenario: Open landing page
Given Go to URL

@Smoke @Regression
Scenario: login with valid credential
Given Enter valid user name and password

@Smoke @Regression
Scenario: login with invalid credential
Given Enter invalid user name and password

@Regression
Scenario: Go to My account
Given Redirect to My account

@EndtoEnd
Scenario: Complete KYC
Given Enter Aadhar and PAN details

@EndtoEnd
Scenario: Verify Email
Given Do email verfication

@Regression
Scenario: First Deopist
Given Deposit Rs 100

@EndtoEnd
Scenario: Second Deopist
Given Deposit Rs 200

@EndtoEnd
Scenario: Withdraw Amount
Given Withdraw Rs 100

@Smoke
Scenario: Go to Lobby
Given open lobby

@Regression @EndtoEnd
Scenario: Select Table
Given Choose Table

@Smoke @EndtoEnd
Scenario: Join table
Given Join the tables