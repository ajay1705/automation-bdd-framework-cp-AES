Feature: Edit Asset

  Scenario Outline: Updating new asset
    Given User Launched browser
    Given User Enters the URL
    And User Clicks the login button
    And User Enters the user email and password "<sheetname>" and row number <RowNumber> and clicks the next button
    And User Successfully launches the default page and navigates to the asset list
    And User Searches for the newly added asset in the asset search field "<sheetname>" and <RowNumber>, clicks on the asset, and navigates to the asset details
    And User Clicks the edit pencil icon
    And User Updates the mandatory field from "<sheetname>" and <RowNumber>
    And User Updates the non-mandatory field from "<sheetname>" and <RowNumber>
    And User Clicks update and navigates to the details screen

    Examples: 
      | sheetname | RowNumber |
      | AssetEdit |         0 |

      
      
      