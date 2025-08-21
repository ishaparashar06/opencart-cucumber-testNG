Feature: OpenCart Automation

@LoginTest
Scenario: Login using valid credentials
Given user opens the website
When user clicks on login
And enters valid email password and clicks on login button
Then user should be directed to the profile/dashboard


@ProductSearch
Scenario: Product Search
Given user opens the website 
When user enters productname in search box and clicks on search button
Then search results should be visible


@CartTest
Scenario: Add product to cart
Given user opens the website
When user enters productname in search box and clicks on search button
And clicks on Add to cart
Then a success message sgould be visible
