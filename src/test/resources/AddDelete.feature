Feature: Add and Delete Functionality 
	Scenario: Add one element to the page 
		Given the user is on the internet herokuapp homepage
		When the user clicks on AddRemove link
		Then the AddDelete page should be displayed
	Scenario: Add two element to the page
		Given the user is on the internet herokuapp homepage
		When the user clicks on AddRemove link
		Then Click on Add link
		Then Verify Delete button is reflected
		Then Click on Add link
		Then Verify two Delete button is present
	Scenario: Delete all delete button
		Given the user is on the internet herokuapp homepage
		When the user clicks on AddRemove link
		Then Click on Add link
		Then Verify Delete button is reflected
		Then Click on Add link
		Then Delete all delete button
		Then Verify no Delete button is present
		
