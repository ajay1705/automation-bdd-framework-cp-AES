Feature: Share Class Add Creation

  Scenario Outline: Creating a new Share Class
    Given User launches the browser
    And User enters the URL
    And User clicks the login button
    And User enters the user email from "<sheetname>" and row number <RowNumber>, then clicks the next button
    And User successfully launches the default page
    When User navigates to the Share Class list screen by clicking on the menu
    And User clicks the "Add" button to navigate to the Share Class creation screen
    And User enters the Share Class Name, Minimum Investment, Effective Date, and Initial NAV from "<sheetname>" and row number <RowNumber>
    And User selects the Investment Currency, Subscription Frequency, Tax Reporting, Tracking Frequency, and Tracked By dropdown values from "<sheetname>" and row number <RowNumber>
    And User enters the Liquidity Abbreviation from "<sheetname>" and row number <RowNumber>
    And User selects the following checkboxes if specified in "<sheetname>" and row number <RowNumber>:
    And User enters the Management Fee and selects the Fee Frequency dropdown from "<sheetname>" and row number <RowNumber>
    And User enters the Performance Fee, selects Payment Frequency, Accrual Frequency, Hurdle Rate, and Hurdle Value from "<sheetname>" and row number <RowNumber>
    And User selects the following checkboxes if specified in "<sheetname>" and row number <RowNumber>:
    And User enters any additional information as needed
    Then User clicks the "Save" button
    And the system navigates to the "Details Share Class" tab
    And the new Share Class is displayed with all entered details

    Examples:
      | sheetname     | RowNumber |
      | ShareClassAdd |         0 |
