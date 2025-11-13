Feature: Delete Asset

  Scenario Outline: Deleting new asset
    Given Users Launching browser
    Given Users enters the URL
    And Users clicks the login button
    And Users enters the user email and password "<sheetname>" and row number <RowNumber> and clicks the next button
    And Users successfully launches the default page and navigates to the asset list
    And And Users searches for the newly added asset in the asset search field "<sheetname>" and <RowNumber> and delete from asset list

    Examples: 
      | sheetname | RowNumber |
      | AssetAdd  |         0 |
