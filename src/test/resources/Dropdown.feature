Feature: Drop down functionality

  Scenario: Select an option from the dropdown
    Given the user is on the internet herokuapp homepage
    When the user clicks on the Dropdown link
    Then the dropdown page should be displayed
   
  Scenario: Select an option from dropdown
    Given the user is on the internet herokuapp homepage
    When the user clicks on the Dropdown link
    And the user selects Option 1 from the dropdown
    Then the selected option should be "Option 1" 
    
   