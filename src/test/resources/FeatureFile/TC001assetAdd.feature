Feature: Add Asset

  Scenario Outline: Creating new asset
    Given User Launching browser
    And User entering url
    And User clicking the login button
    And User entering the user email "<sheetname>" and row number <RowNumber> and clicking next button
    And User sccuessfully launched the default page
    When User Clicking asset menus successfully navigate to asset list screen
    When User Clik add button successfully navigate to asset add screen
    And User enter asset name and abbreviation name "<sheetname>" and row number <RowNumber>
    And Select Asset manager select security select strategy from drop dowm "<sheetname>" and row number <RowNumber>
    And Select Non mandatory field Investment Status Asset Status Primary Analyst Secondary Analyst Asset Class Sub Strategy Sector Sub Sector Region Sub Region "<sheetname>" and row number <RowNumber>
    And Enter Strategy Description
    Then User click save button

    Examples: 
      | sheetname | RowNumber |
      | AssetAdd  |         0 |
