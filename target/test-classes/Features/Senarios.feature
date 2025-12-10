Feature: Amazon Today's Deal and Product Search

@tag1
Scenario: To Verify the today's deal Page
Given Launch the Browser
When  User click the today's deal options
Then  Assert the today's deal page by title
When  User click the first product in today's deal page
Then  Assert the product name
When  User Navigate back to the today's deal
And   User click the next product in today's deal page
Then  Assert that product name
Then  close the Browser

@tag2
Scenario Outline: To Peform the search operation
Given Launch the WebPage
When User search the product on the page "<Search>"
And  User click the product name  on that page "<Search>"
Then Assert the first search product name with title "<Search>"
And  Close the Webpage 
Examples:
        | Search |
        | Watches|
        | Shoes  |
        | Laptop |
