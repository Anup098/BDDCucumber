Feature:Login
Background:Given open chrome Browser
When open url "https://practicetestautomation.com/practice-test-login/"
@Positive
Scenario Outline:Login with valid input
Given open chrome Browser
When open url "https://practicetestautomation.com/practice-test-login/"
And enter username "<username>" password "<password>"
And click submit button
Then   verify title "Logged In Successfully | Practice Test Automation"
When quit the browser

@Negative
Scenario Outline:Login with valid input
And enter username "<username>" password "<password>"
And click submit button
Then   verify title "Logged In Successfully | Practice Test Automation"
When quit the browser

Examples:
|username|password|
|student|Password123|
|uihguw|iuerngkj|
|iuhbjk|iuwrnth|
|kuwrhtion|iuwthgw|
