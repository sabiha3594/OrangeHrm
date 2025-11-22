@Smoke @Functional
Feature:Login function test 

Background:
Given open any browser
And go to application page

@Positive @OH-5
Scenario:Login should pass with valid credential

When put valid user
And put valid password
And click login button
Then login should pass and logout should visible

@Negative @OH-6
Scenario:Login should fail with wrong password

When put valid user
And put wrong password
And click login button
Then login should fail and logout should not visible
