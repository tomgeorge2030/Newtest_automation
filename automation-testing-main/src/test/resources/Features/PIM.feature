Feature: To verify PIM module functionalities
Registered user should be able to use all functionalities of PIM module

@PIM @PIM_01
Scenario Outline: To verify Navigate to the PIM module
When User enters valid email address
And Enter valid password
And Clicks on Sign in button
And User mouse hovers over PIM and clicks on it

@PIM @PIM_02
Scenario Outline: To verify Adding Employees one by one (3-4 employees)
When User enters valid email address
And Enter valid password
And Clicks on Sign in button
And User mouse hovers over PIM and clicks on it
And User Onclicks Add button
And User Add Employee
And User mouse hovers over PIM and clicks on it
And User Onclicks Add button
And User Add Employee
And User mouse hovers over PIM and clicks on it
And User Onclicks Add button
And User Add Employee
And User mouse hovers over PIM and clicks on it
And User scroll down and verify the added employees
Then Successfully added three employees