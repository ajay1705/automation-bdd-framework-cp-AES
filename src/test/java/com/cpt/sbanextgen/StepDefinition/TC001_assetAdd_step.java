package com.cpt.sbanextgen.StepDefinition;

import java.awt.AWTException;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.openxml4j.exceptions.OpenXML4JException;

import com.cpt.sbanextgen.BaseTest;
import com.cpt.sbanextgen.CommonMethods;
import com.cpt.sbanextgen.ExcelReader;
import com.cpt.sbanextgen.Pages.TC001_assetAdd_page;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TC001_assetAdd_step extends BaseTest{
	
	    private TC001_assetAdd_page Add;
	    private CommonMethods common;
	    private ExcelReader reader;
	    
	    public TC001_assetAdd_step() {
	        reader = new ExcelReader(); 
	    }

	    @Before 
	    public void setUp() {
	        Add = new TC001_assetAdd_page(driver); 
	        common = new CommonMethods(driver);
	    }

	    
	@Given("User Launching browser")
	public void user_Launching_browser() {
		launchBrowser();

	}

	@Given("User entering url")
	public void user_entering_url() {
		driver.get("https://nextgen/");
		driver.manage().window().maximize();
		try {
			common.zoomOut();
		} catch (AWTException e) {

			e.printStackTrace();
		}

	}

	@Given("User clicking the login button")
	public void user_clicking_the_login_button() throws InterruptedException {

		Add.ClickLogin();
	}

	@Given("User entering the user email {string} and row number {int} and clicking next button")
	public void user_entering_the_user_email_and_row_number_and_clicking_next_button(String sheetName, Integer rowNumber) throws InterruptedException, InvalidFormatException, IOException {
		List<Map<String, String>> testData = reader
				.getData("C:\\workspace\\NextGen\\src\\test\\resources\\data\\TestData.xlsx", sheetName);
		String email = testData.get(rowNumber).get("Email ID");
		String password = testData.get(rowNumber).get("Password");
		Add.Credentials(email, password);

	}

	@Given("User sccuessfully launched the default page")
	public void user_sccuessfully_launched_the_default_page() {
		Add.Click_Signin();
	}

	@When("User Clicking asset menus successfully navigate to asset list screen")
	public void user_Clicking_asset_menus_successfully_navigate_to_asset_list_screen() {
		Add.Click_asset_menu();

	}

	@When("User Clik add button successfully navigate to asset add screen")
	public void user_Clik_add_button_successfully_navigate_to_asset_add_screen() {
		Add.Click_Addbutton();

	}

	@When("User enter asset name and abbreviation name {string} and row number {int}")
	public void user_enter_asset_name_and_abbreviation_name_and_row_number(String sheetName, Integer rownumber)
			throws OpenXML4JException, IOException {
		List<Map<String, String>> testData = reader
				.getData("C:\\workspace\\NextGen\\src\\test\\resources\\data\\TestData.xlsx", sheetName);
		String assetname = testData.get(rownumber).get("Asset Name");
		String abbname = testData.get(rownumber).get("Abbreviation Name");
		Add.Enter_AssetName_Abb_Name(assetname, abbname);

	}

	@When("Select Asset manager select security select strategy from drop dowm {string} and row number {int}")
	public void select_Asset_manager_select_security_select_strategy_from_drop_dowm_and_row_number(String sheetName,
			Integer rownumber) throws InvalidFormatException, IOException, InterruptedException {
		List<Map<String, String>> testData = reader
				.getData("C:\\workspace\\NextGen\\src\\test\\resources\\data\\TestData.xlsx", sheetName);
		String SecurityType = testData.get(rownumber).get("Security Type");
		String AssetManager = testData.get(rownumber).get("Asset Manager");
		String Statergy = testData.get(rownumber).get("Strategy");
		Add.Entering_mandatory(SecurityType, AssetManager, Statergy);
	}

	@When("Select Non mandatory field Investment Status Asset Status Primary Analyst Secondary Analyst Asset Class Sub Strategy Sector Sub Sector Region Sub Region {string} and row number {int}")
	public void select_non_mandatory_field_investment_status_asset_status_primary_analyst_secondary_analyst_asset_class_sub_strategy_sector_sub_sector_region_sub_region_and_row_number(String sheetName, Integer rownumber) throws InterruptedException, InvalidFormatException, IOException {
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
		Add.Enter_nonmanotoryField(InvestmentStatus, AssetStatus, PrimaryAnalyst, SecondaryAnalyst, AssetClass,
				SubStrategy, Sector, SubSector, Region, Classification);
	}
	
	

	@When("Enter Strategy Description")
	public void enter_Strategy_Description() {
		Add.Strategy_Description();
	}

	@Then("User click save button")
	public void user_click_save_button() {
		Add.Click_Save();
	}
}
