package com.cpt.sbanextgen.StepDefinition;

import java.awt.AWTException;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

import com.cpt.sbanextgen.BaseTest;
import com.cpt.sbanextgen.CommonMethods;
import com.cpt.sbanextgen.ExcelReader;
import com.cpt.sbanextgen.Pages.TC001_assetAdd_page;
import com.cpt.sbanextgen.Pages.TC002_assetEdit_pages;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;

public class TC002_assetEdit_step extends BaseTest{
	private TC002_assetEdit_pages Edit;
    private CommonMethods common;
    private ExcelReader reader;
    
    public TC002_assetEdit_step() {
        reader = new ExcelReader(); 
    }

    @Before 
    public void setUp() {
        Edit = new TC002_assetEdit_pages(driver); 
        common = new CommonMethods(driver);
    }
	@Given("User Launched browser")
	public void user_launched_browser() {
		launchBrowser();
		
	}

	@Given("User Enters the URL")
	public void user_enters_the_url() {
		driver.get("https://nextgen/");
		driver.manage().window().maximize();
		try {
			common.zoomOut();
		} catch (AWTException e) {

			e.printStackTrace();
		}
	}

	@Given("User Clicks the login button")
	public void user_clicks_the_login_button() throws InterruptedException {
		Edit.ClickLogin();
	}

	@Given("User Enters the user email and password {string} and row number {int} and clicks the next button")
	public void user_enters_the_user_email_and_password_and_row_number_and_clicks_the_next_button(String sheetName, Integer rowNumber) throws InterruptedException, InvalidFormatException, IOException {
		List<Map<String, String>> testData = reader
				.getData("C:\\workspace\\NextGen\\src\\test\\resources\\data\\TestData.xlsx", sheetName);
		String email = testData.get(rowNumber).get("Email ID");
		String password = testData.get(rowNumber).get("Password");
		Edit.Credentials(email, password);
		
	}

	@Given("User Successfully launches the default page and navigates to the asset list")
	public void user_successfully_launches_the_default_page_and_navigates_to_the_asset_list() {
		Edit.Click_Signin();
		Edit.Click_asset_menu();
	}

	@Given("User Searches for the newly added asset in the asset search field {string} and {int}, clicks on the asset, and navigates to the asset details")
	public void user_searches_for_the_newly_added_asset_in_the_asset_search_field_and_clicks_on_the_asset_and_navigates_to_the_asset_details(String sheetName, Integer rowNumber) throws InterruptedException, InvalidFormatException, IOException {
		List<Map<String, String>> testData = reader
				.getData("C:\\workspace\\NextGen\\src\\test\\resources\\data\\TestData.xlsx", sheetName);
		String AssetSearch = testData.get(rowNumber).get("Asset Search");
		Edit.SearchAsset(AssetSearch, AssetSearch);
	}

	@Given("User Clicks the edit pencil icon")
	public void user_clicks_the_edit_pencil_icon() throws InterruptedException {
		Edit.EditView();
	}

	@Given("User Updates the mandatory field from {string} and {int}")
	public void user_updates_the_mandatory_field_from_and(String sheetName, Integer rownumber) throws InterruptedException, InvalidFormatException, IOException {
		List<Map<String, String>> testData = reader
				.getData("C:\\workspace\\NextGen\\src\\test\\resources\\data\\TestData.xlsx", sheetName);
		String assetname = testData.get(rownumber).get("Asset Name");
		String abbname = testData.get(rownumber).get("Abbreviation Name");
		Edit.UpdateAssetName(assetname);
		Edit.UpdateAbbName(abbname);
		String SecurityType = testData.get(rownumber).get("Security Type");
		String AssetManager = testData.get(rownumber).get("Asset Manager");
		String Statergy = testData.get(rownumber).get("Strategy");
		Edit.updateMandatoryField(SecurityType, AssetManager, Statergy);
	}

	@Given("User Updates the non-mandatory field from {string} and {int}")
	public void user_updates_the_non_mandatory_field_from_and(String sheetName, Integer rownumber) throws InterruptedException, InvalidFormatException, IOException {
		List<Map<String, String>> testData = reader
				.getData("C:\\workspace\\NextGen\\src\\test\\resources\\data\\TestData.xlsx", sheetName);
		String InvestmentStatus = testData.get(rownumber).get("Investment Status");
		String AssetStatus = testData.get(rownumber).get("Asset Status");
		String PrimaryAnalyst = testData.get(rownumber).get("Primary Analyst");
		String SecondaryAnalyst = testData.get(rownumber).get("Secondary Analyst");
		String AssetClass = testData.get(rownumber).get("Asset Class");
		String SubStrategy = testData.get(rownumber).get("Sub Strategy");
		String Sector = testData.get(rownumber).get("Sector");
		String SubSector = testData.get(rownumber).get("Sub Sector");
		String Region = testData.get(rownumber).get("Region");
		String Classification = testData.get(rownumber).get("Classification");
		Edit.updateNonMandatoryField(InvestmentStatus, AssetStatus, PrimaryAnalyst, SecondaryAnalyst, AssetClass, SubStrategy, Sector, SubSector, Region, Classification);
	}

	@Given("User Clicks update and navigates to the details screen")
	public void user_clicks_update_and_navigates_to_the_details_screen() throws InterruptedException {
		Edit.ClickUpdate();
		
		
		
		
		
		
	}

}
