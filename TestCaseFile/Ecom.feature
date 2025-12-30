Feature:Create id and purchase a product
Scenario: Successful Login with valid input and purchase a product
Given user launch the browser
When user open url "http://www.automationpractice.pl/index.php"
And click SignPage and enter valid email id and next
And fill the PersonalDetail and next
Then click Firstaddress
And fill the Address
And Select the Product
And then click Chechout
Then Page title should be "Order confirmation - My Shop"