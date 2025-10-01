Feature: Modal Submission

Scenario: Verify that the submission modal contains the correct data
Given that the user is on the ToolsQA website
When the user enters the necessary details
Then the user should see that the information in the modal is the same from the users input


Scenario: Verify that the user can add in Web Tables page
Given that the user is on the ToolsQA website
And the user navigate to Web Tables page
When the user tries to add an entry
Then the user should see the new data is added on the list

Scenario: Verify that the user can edit in Web Tables page
Given that the user is on the ToolsQA website
And the user navigate to Web Tables page
When the user tries to add an entry
When the user tries to edit a data
Then the user should see the new details on the list

Scenario: Verify that the user can delete in Web Tables page
Given that the user is on the ToolsQA website
And the user navigate to Web Tables page
When the user tries to add an entry
When the user tries to delete an entry
Then Verify that the data is deleted from the list